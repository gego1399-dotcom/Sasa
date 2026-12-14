package com.incognia.internal;

import A.B;

/* loaded from: classes.dex */
public final class hJ implements Eh {

    /* renamed from: b, reason: collision with root package name */
    public static final hJ f37327b = new hJ();

    /* renamed from: W, reason: collision with root package name */
    public static final String f37326W = (String) wGk.f38464Ra.getValue();

    /* renamed from: f9, reason: collision with root package name */
    public static final String f37328f9 = (String) wGk.ipG.getValue();
    public static final String sVU = (String) wGk.ZkK.getValue();
    public static final String gmP = (String) wGk.BxN.getValue();

    @Override // com.incognia.internal.Eh
    public final String W() {
        return sVU;
    }

    @Override // com.incognia.internal.Eh
    public final String b() {
        return "DROP TABLE IF EXISTS " + f37326W;
    }

    @Override // com.incognia.internal.Eh
    public final String f9() {
        StringBuilder sb2 = new StringBuilder("CREATE TABLE IF NOT EXISTS ");
        sb2.append(f37326W);
        sb2.append(" (_id INTEGER PRIMARY KEY,");
        sb2.append(gmP);
        sb2.append(" TEXT,");
        sb2.append(f37328f9);
        sb2.append(" TEXT,");
        return B.q(sb2, sVU, " INTEGER)");
    }

    @Override // com.incognia.internal.Eh
    public final String gmP() {
        return f37326W;
    }

    @Override // com.incognia.internal.Eh
    public final String sVU() {
        return gmP;
    }
}
