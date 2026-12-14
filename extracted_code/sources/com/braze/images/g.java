package com.braze.images;

import B5.Z;
import Bj.h;
import Cj.i;
import Rh.C;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.TrafficStats;
import android.widget.ImageView;
import com.braze.R$string;
import com.braze.enums.BrazeViewBounds;
import com.braze.support.BrazeLogger;
import dl.G;
import dl.J;
import dl.W;
import il.o;
import kl.C4061e;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class g extends i implements Function2 {

    /* renamed from: a, reason: collision with root package name */
    public Bitmap f24567a;

    /* renamed from: b, reason: collision with root package name */
    public int f24568b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ DefaultBrazeImageLoader f24569c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f24570d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f24571e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ BrazeViewBounds f24572f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ImageView f24573g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(DefaultBrazeImageLoader defaultBrazeImageLoader, Context context, String str, BrazeViewBounds brazeViewBounds, ImageView imageView, Continuation continuation) {
        super(2, continuation);
        this.f24569c = defaultBrazeImageLoader;
        this.f24570d = context;
        this.f24571e = str;
        this.f24572f = brazeViewBounds;
        this.f24573g = imageView;
    }

    public static final String a(String str) {
        return C.p("Failed to retrieve bitmap from url: ", str);
    }

    @Override // Cj.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f24569c, this.f24570d, this.f24571e, this.f24572f, this.f24573g, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        return ((g) create((G) obj, (Continuation) obj2)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // Cj.a
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
        String str;
        Object coroutine_suspended = h.getCOROUTINE_SUSPENDED();
        int i10 = this.f24568b;
        if (i10 == 0) {
            ResultKt.a(obj);
            TrafficStats.setThreadStatsTag(1337);
            Bitmap bitmapFromUrl = this.f24569c.getBitmapFromUrl(this.f24570d, this.f24571e, this.f24572f);
            if (bitmapFromUrl == null) {
                BrazeLogger brazeLogger = BrazeLogger.INSTANCE;
                str = DefaultBrazeImageLoader.TAG;
                BrazeLogger.brazelog$default(brazeLogger, str, (BrazeLogger.Priority) null, (Throwable) null, false, (Function0) new Z(this.f24571e, 25), 14, (Object) null);
            } else {
                String str2 = this.f24571e;
                Object tag = this.f24573g.getTag(R$string.com_braze_image_lru_cache_image_url_key);
                Intrinsics.b(tag, "null cannot be cast to non-null type kotlin.String");
                if (Intrinsics.areEqual(str2, (String) tag)) {
                    C4061e c4061e = W.f42970a;
                    el.c cVar = o.f47249a;
                    e eVar = new e(this.f24573g, bitmapFromUrl, null);
                    this.f24567a = bitmapFromUrl;
                    this.f24568b = 1;
                    if (J.C(cVar, eVar, this) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    bitmap = bitmapFromUrl;
                }
            }
            return Unit.INSTANCE;
        }
        if (i10 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        bitmap = this.f24567a;
        ResultKt.a(obj);
        BrazeViewBounds brazeViewBounds = this.f24572f;
        ImageView imageView = this.f24573g;
        imageView.addOnLayoutChangeListener(new f(brazeViewBounds, imageView, bitmap));
        return Unit.INSTANCE;
    }
}
