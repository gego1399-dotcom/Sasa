package com.incognia.internal;

import com.google.android.gms.appset.AppSetIdInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class hIA extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ O f37325b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hIA(O o3) {
        super(1);
        this.f37325b = o3;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        AppSetIdInfo appSetIdInfo = (AppSetIdInfo) obj;
        this.f37325b.invoke(new N6W(appSetIdInfo.getId(), appSetIdInfo.getScope()));
        return Unit.INSTANCE;
    }
}
