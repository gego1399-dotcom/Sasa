package com.incognia.internal;

import android.location.Location;
import dg.C2979j;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class QYW extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ toE f36296W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ V2 f36297b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public QYW(V2 v22, toE toe) {
        super(1);
        this.f36297b = v22;
        this.f36296W = toe;
    }

    public final void b(Location location) {
        V2 v22 = this.f36297b;
        njO.b(v22, new C2979j(location, this.f36296W, v22, 2));
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        b((Location) obj);
        return Unit.INSTANCE;
    }

    public static final void b(Location location, toE toe, V2 v22) {
        if (location == null) {
            toe.b(null);
        } else {
            toe.b(v22.olU.b(new Pair(location, v22.PqK.b(location))));
        }
    }
}
