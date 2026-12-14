package com.huawei.hms.framework.common;

import Ef.a;
import za.i;

/* loaded from: classes4.dex */
public class SecurityRandomHelper {
    public static volatile SecurityRandomHelper instance;

    private SecurityRandomHelper() {
    }

    public static SecurityRandomHelper getInstance() {
        if (instance == null) {
            synchronized (SecurityRandomHelper.class) {
                try {
                    if (instance == null) {
                        i.e("EncryptUtil");
                        instance = new SecurityRandomHelper();
                    }
                } finally {
                }
            }
        }
        return instance;
    }

    public byte[] generateSecureRandom(int i10) {
        return a.b(i10);
    }

    public String generateSecureRandomStr(int i10) {
        return a.c(i10);
    }
}
