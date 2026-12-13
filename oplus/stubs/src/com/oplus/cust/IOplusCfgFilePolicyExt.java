package com.oplus.cust;

import java.io.File;

public interface IOplusCfgFilePolicyExt {
    File getCfgTopPriorityFile(String name, String prefix, int slotId);
}
