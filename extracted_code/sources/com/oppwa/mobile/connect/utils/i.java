package com.oppwa.mobile.connect.utils;

import android.os.Bundle;
import java.util.Map;
import java.util.function.Function;

/* loaded from: classes4.dex */
public final /* synthetic */ class i implements Function {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f40011a;

    public /* synthetic */ i(int i10) {
        this.f40011a = i10;
    }

    @Override // java.util.function.Function
    public final Object apply(Object obj) {
        Map c2;
        Map b7;
        Integer[] a2;
        Map a10;
        switch (this.f40011a) {
            case 0:
                return ((b) obj).a();
            case 1:
                return Integer.valueOf((String) obj);
            case 2:
                c2 = ParcelUtils.c((Bundle) obj);
                return c2;
            case 3:
                b7 = ParcelUtils.b((Bundle) obj);
                return b7;
            case 4:
                a2 = ParcelUtils.a((Object[]) obj);
                return a2;
            case 5:
                return String.valueOf((Integer) obj);
            default:
                a10 = ParcelUtils.a((Bundle) obj);
                return a10;
        }
    }
}
