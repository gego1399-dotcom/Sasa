package com.shakebugs.shake.internal.view;

import android.content.Context;
import android.view.View;
import com.shakebugs.shake.R;
import com.shakebugs.shake.internal.oa;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class i extends Lambda implements Function1 {

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f41353c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(Context context) {
        super(1);
        this.f41353c = context;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        View it = (View) obj;
        Intrinsics.d(it, "it");
        oa oaVar = oa.f40946a;
        int i10 = R.string.shake_sdk_logo_link;
        Context context = this.f41353c;
        String string = context.getString(i10);
        Intrinsics.c(string, "context.getString(R.string.shake_sdk_logo_link)");
        oaVar.a(context, string);
        return Unit.INSTANCE;
    }
}
