package com.incognia.internal;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;

/* loaded from: classes.dex */
public final class OVS implements P0 {

    /* renamed from: J, reason: collision with root package name */
    public Set f36104J;
    public Set PqK;

    /* renamed from: V, reason: collision with root package name */
    public Set f36105V;

    /* renamed from: W, reason: collision with root package name */
    public final Vl f36106W;

    /* renamed from: b, reason: collision with root package name */
    public final S0A f36107b;

    /* renamed from: f9, reason: collision with root package name */
    public final Vpc f36108f9;
    public final Lazy gmP = LazyKt.lazy(w8d.f38394b);
    public Jme olU;
    public final EGE sVU;

    /* renamed from: R, reason: collision with root package name */
    public static final String f36103R = (String) wGk.tR.getValue();
    public static final String DOu = (String) wGk.ioA.getValue();
    public static final String IB = (String) wGk.Glr.getValue();
    public static final String[] Qs = {(String) wGk.Q7P.getValue()};

    /* renamed from: E, reason: collision with root package name */
    public static final String[] f36102E = {(String) wGk.g4p.getValue(), (String) wGk.f38401A4.getValue()};

    public OVS(S0A s0a, Vl vl2, Vpc vpc, EGE ege) {
        this.f36107b = s0a;
        this.f36106W = vl2;
        this.f36108f9 = vpc;
        this.sVU = ege;
    }

    @Override // com.incognia.internal.P0
    public final String W() {
        return (String) this.gmP.getValue();
    }

    @Override // com.incognia.internal.P0
    public final boolean b() {
        return true;
    }

    public final LinkedHashMap f9() {
        Jme jme = this.olU;
        if (jme == null) {
            jme = null;
        }
        LinkedHashMap linkedHashMap = jme.f35753W;
        if (linkedHashMap == null) {
            return null;
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String str = (String) entry.getKey();
            Set set = this.f36105V;
            if (set == null) {
                set = null;
            }
            if (set.contains(str)) {
                linkedHashMap2.put(entry.getKey(), entry.getValue());
            }
        }
        return linkedHashMap2;
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x00bd A[Catch: all -> 0x0029, TryCatch #1 {all -> 0x0029, blocks: (B:2:0x0000, B:4:0x0025, B:5:0x002c, B:7:0x0050, B:8:0x0053, B:10:0x0078, B:11:0x007b, B:19:0x0094, B:22:0x00ab, B:25:0x00b0, B:28:0x00b9, B:30:0x00bd, B:32:0x00c8, B:35:0x00d7, B:40:0x00dc, B:42:0x00f2, B:43:0x00fc, B:45:0x010e, B:46:0x0116), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00f2 A[Catch: all -> 0x0029, TryCatch #1 {all -> 0x0029, blocks: (B:2:0x0000, B:4:0x0025, B:5:0x002c, B:7:0x0050, B:8:0x0053, B:10:0x0078, B:11:0x007b, B:19:0x0094, B:22:0x00ab, B:25:0x00b0, B:28:0x00b9, B:30:0x00bd, B:32:0x00c8, B:35:0x00d7, B:40:0x00dc, B:42:0x00f2, B:43:0x00fc, B:45:0x010e, B:46:0x0116), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x010e A[Catch: all -> 0x0029, TryCatch #1 {all -> 0x0029, blocks: (B:2:0x0000, B:4:0x0025, B:5:0x002c, B:7:0x0050, B:8:0x0053, B:10:0x0078, B:11:0x007b, B:19:0x0094, B:22:0x00ab, B:25:0x00b0, B:28:0x00b9, B:30:0x00bd, B:32:0x00c8, B:35:0x00d7, B:40:0x00dc, B:42:0x00f2, B:43:0x00fc, B:45:0x010e, B:46:0x0116), top: B:1:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00db  */
    @Override // com.incognia.internal.P0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void b(com.incognia.internal.yE r11, com.incognia.internal.WA r12) {
        /*
            Method dump skipped, instructions count: 307
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.incognia.internal.OVS.b(com.incognia.internal.yE, com.incognia.internal.WA):void");
    }
}
