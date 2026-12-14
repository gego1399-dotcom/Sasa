package Qc;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import kotlin.jvm.internal.k;

/* loaded from: classes3.dex */
public final class c extends k {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f12815a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ TextPaint f12816b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ k f12817c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f12818d;

    public c(d dVar, Context context, TextPaint textPaint, k kVar) {
        this.f12818d = dVar;
        this.f12815a = context;
        this.f12816b = textPaint;
        this.f12817c = kVar;
    }

    @Override // kotlin.jvm.internal.k
    public final void M(int i10) {
        this.f12817c.M(i10);
    }

    @Override // kotlin.jvm.internal.k
    public final void N(Typeface typeface, boolean z5) {
        this.f12818d.g(this.f12815a, this.f12816b, typeface);
        this.f12817c.N(typeface, z5);
    }
}
