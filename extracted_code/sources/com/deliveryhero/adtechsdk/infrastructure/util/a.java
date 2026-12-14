package com.deliveryhero.adtechsdk.infrastructure.util;

import com.deliveryhero.adtechsdk.infrastructure.util.ObservableCollection;
import dl.Y;
import el.c;

/* loaded from: classes3.dex */
public final /* synthetic */ class a implements Y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26655a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f26656b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Object f26657c;

    public /* synthetic */ a(int i10, Object obj, Object obj2) {
        this.f26655a = i10;
        this.f26656b = obj;
        this.f26657c = obj2;
    }

    @Override // dl.Y
    public final void dispose() {
        switch (this.f26655a) {
            case 0:
                ObservableCollection.observe$lambda$0((ObservableCollection) this.f26656b, (ObservableCollection.OnCollectionChangedCallback) this.f26657c);
                break;
            default:
                c cVar = (c) this.f26656b;
                cVar.f44242b.removeCallbacks((Runnable) this.f26657c);
                break;
        }
    }
}
