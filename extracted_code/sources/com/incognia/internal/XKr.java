package com.incognia.internal;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt;

/* loaded from: classes.dex */
public final class XKr {

    /* renamed from: W, reason: collision with root package name */
    public static final String f36703W = (String) wGk.eAG.getValue();

    /* renamed from: f9, reason: collision with root package name */
    public static final String f36704f9 = (String) wGk.w25.getValue();

    /* renamed from: b, reason: collision with root package name */
    public final ozT f36705b = new ozT(OCd.f36080b, eIC.f37150b, f36704f9);

    public final List b() {
        List list = (List) QHn.f36286b.b(new Xw(this.f36705b), f36703W);
        return list != null ? CollectionsKt.I0(list) : new ArrayList();
    }
}
