package android.telephony;

import android.content.Context;
import java.util.ArrayList;
import java.util.List;

public final class ColorOSTelephonyManager {
    private ColorOSTelephonyManager() {}

    public static int colorgetActiveSubInfoCount(Context context) {
        return colorgetActiveSubInfoList(context).size();
    }

    public static List colorgetActiveSubInfoList(Context context) {
        try {
            SubscriptionManager manager = SubscriptionManager.from(context);
            List<SubscriptionInfo> infos = manager.getActiveSubscriptionInfoList();
            return infos != null ? infos : new ArrayList<>();
        } catch (RuntimeException e) {
            return new ArrayList<>();
        }
    }

    public static List colorgetSubInfoUsingSlotId(Context context, int slotId) {
        List<SubscriptionInfo> result = new ArrayList<>();
        for (Object info : colorgetActiveSubInfoList(context)) {
            SubscriptionInfo subscription = (SubscriptionInfo) info;
            if (subscription.getSimSlotIndex() == slotId) {
                result.add(subscription);
            }
        }
        return result;
    }
}
