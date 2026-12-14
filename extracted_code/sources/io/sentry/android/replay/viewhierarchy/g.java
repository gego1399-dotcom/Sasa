package io.sentry.android.replay.viewhierarchy;

import V3.r;
import android.graphics.Rect;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class g {

    /* renamed from: a, reason: collision with root package name */
    public final int f48973a;

    /* renamed from: b, reason: collision with root package name */
    public final int f48974b;

    /* renamed from: c, reason: collision with root package name */
    public final float f48975c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f48976d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f48977e;

    /* renamed from: f, reason: collision with root package name */
    public final Rect f48978f;

    /* renamed from: g, reason: collision with root package name */
    public ArrayList f48979g;

    public g(int i10, int i11, float f6, g gVar, boolean z5, boolean z6, Rect rect) {
        this.f48973a = i10;
        this.f48974b = i11;
        this.f48975c = f6;
        this.f48976d = z5;
        this.f48977e = z6;
        this.f48978f = rect;
    }

    public final void a(r rVar) {
        ArrayList arrayList;
        if (!((Boolean) rVar.invoke(this)).booleanValue() || (arrayList = this.f48979g) == null) {
            return;
        }
        Intrinsics.checkNotNull(arrayList);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((g) it.next()).a(rVar);
        }
    }
}
