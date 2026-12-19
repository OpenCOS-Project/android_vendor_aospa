# ColorOS Translate on OpenColor

## Online text translate: known failure (v44, 2026-12-18)

Symptom: typing in text translate never returns a result. Logcat
(`logcat-v44-tradutor.txt`, device test) shows, per keystroke:

- `com.coloros.translate` calls AIUnit `generateTextTranslate`
  (en -> pt, request `region='br'`, `deviceModel='motorola edge 30 pro'`).
- AIUnit status: `product: full, region: domestic, auth: true`.
  The `ai_omni` unit (188748544, version 1021, `CN`) is present and
  available (`state=3`); it is downloaded at runtime, not shipped in
  the ROM.
- The plugin POSTs to `odin-inference-cn.allawntech.com` and the HTTP
  call itself succeeds (`onSuccess`).
- Decrypting the response then fails in AndesCryptoKit
  (`ServiceBasedKMS`): `getCipherMaterialEntityV1: parse v1 material
  failed ... input ended unexpectedly`, `cipher material is null`,
  `EngineTransCipher.read` NPE in `DecryptUtils.teeDecryptBase64`.
- The null plaintext is parsed as JSON, producing
  `IllegalStateException: Not a JSON Object: null`, surfaced as
  AIUnit error `800001` / translate error `-2000`. No offline
  fallback is attempted; the request retries per keystroke
  (111 requests in the capture).

Root cause, from log + dex (`com.coloros.translate.apk` classes.dex,
`CountryRegionMapper`, `DomainBuilder`, `NewTextRecognizeHelper`):

- The donor AIUnit/Translate build is the domestic (CN) flavor
  (`domesticRelease`); region switching is stubbed out
  (`handleRegionChangeAsync: domestic stub, skip`). There is no
  overseas endpoint set in the donor APKs: config/download hosts are
  `*-cn.allawntech.com` only.
- Host and KMS public key are selected per region
  (cn/in/sg/eu/us; BR maps to the sg list). The runtime plugin
  nevertheless used the CN host while the request carried
  `region='br'` and a non-Oplus device model, and the CN service
  returned a payload whose cipher material does not parse with the
  client key material. This is not an account problem
  (`auth: true`) and not a missing retained plugin: the retained
  CN units (`cloudEntityExtraction`, `fullsearchllm`,
  `livephotomatting`) are not in the ROM and are not on this path;
  online text translate depends on the downloaded `ai_omni` CN unit.
- `vendor.oplus.hardware.cryptoeng` is only a client jar in the ROM;
  there is no Oplus cryptoeng HAL service on hiphi. The KMS path
  itself is software (HPKE/ECC), so the failure is the
  region/key/host mismatch above, not a missing TEE service.

No endpoint was invented or swapped: pointing the CN-flavor client
at a guessed overseas host would still mismatch its KMS key and
unit config. A real online fix needs an overseas AIUnit/Translate
donor (outside the single-donor PLK110 rule) or a server response
that validates for BR, neither of which is available.

## Working path: offline translate

The donor app ships an offline engine (`AiOfflineTextTranslateClient`,
`aiunit_translate_offline`, `libmt_decoder.so`) with downloadable
language packages. That is the supported path on OpenColor.

Checklist (text translate):

1. Open Translate, open the offline/download entry, download the
   English and Portuguese language packages on Wi-Fi.
2. Enable offline mode in Translate settings (or airplane mode to
   force it: `translate net is no --> offline only`).
3. Type `Hi, how are you` with en -> pt; expect a local result with
   no `GenTextTranslateTask` / `800001` lines in logcat.
4. Repeat pt -> en.
5. If the package download itself fails, capture logcat filtered by
   `AIUnit|OppoTranslation|Offline` before changing anything.

## Region alignment seed

`com.android.incallui.region_cn=false` is seeded in AppFeature so
the translate-app copy of `initHostName` resolves overseas
(Locale country) instead of CN. This aligns screen/photo/ASR host
selection with the BR props (`persist.sys.oplus.region=BR`); it is
not claimed to fix the downloaded `ai_omni` plugin path above.
Verify on the next build: logcat DNS line should no longer show
`odin-inference-cn` for in-app paths, and text translate should be
judged by the offline checklist, not by the online error.
