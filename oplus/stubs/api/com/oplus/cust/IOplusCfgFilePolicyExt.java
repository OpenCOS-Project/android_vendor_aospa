package com.oplus.cust;

import java.io.File;
import java.util.Collections;
import java.util.List;

public interface IOplusCfgFilePolicyExt {
    File getCfgTopPriorityFile(String name, String prefix, int slotId);

    default List getCfgLevelList(String name, int slotId) {
        return Collections.emptyList();
    }
}
