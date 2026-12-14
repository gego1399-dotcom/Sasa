package com.oppwa.mobile.connect.utils;

import android.os.Bundle;
import android.os.Parcelable;
import i3.RunnableC3658B;
import java.util.concurrent.Executor;
import java.util.function.BiConsumer;
import o2.v;

/* loaded from: classes4.dex */
public final /* synthetic */ class g implements BiConsumer {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39983a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f39984b;

    public /* synthetic */ g(int i10, Object obj) {
        this.f39983a = i10;
        this.f39984b = obj;
    }

    @Override // java.util.function.BiConsumer
    public final void accept(Object obj, Object obj2) {
        switch (this.f39983a) {
            case 0:
                ((Bundle) this.f39984b).putString((String) obj, (String) obj2);
                break;
            case 1:
                ((Bundle) this.f39984b).putParcelable((String) obj, (Parcelable) obj2);
                break;
            case 2:
                ParcelUtils.a((Bundle) this.f39984b, (String) obj, (Integer) obj2);
                break;
            default:
                int i10 = 27;
                ((Executor) obj2).execute(new RunnableC3658B(i10, (Q1.a) obj, (v) this.f39984b));
                break;
        }
    }
}
