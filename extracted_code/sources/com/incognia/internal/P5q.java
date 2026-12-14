package com.incognia.internal;

/* loaded from: classes4.dex */
public abstract class P5q {
    public static final boolean b(BGx bGx, jVu jvu) {
        double d7 = bGx.f35197b;
        if (-90.0d > d7 || d7 > 90.0d) {
            return false;
        }
        double d8 = bGx.f35196W;
        return -180.0d <= d8 && d8 <= 180.0d && ((Boolean) jvu.f37481W.invoke(bGx)).booleanValue() && ((Boolean) jvu.f37482b.invoke(bGx)).booleanValue() && ((Boolean) jvu.f37483f9.invoke(bGx)).booleanValue();
    }
}
