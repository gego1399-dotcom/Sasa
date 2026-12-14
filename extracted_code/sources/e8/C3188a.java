package e8;

import f8.c;
import f8.d;
import f8.e;
import f8.f;
import f8.g;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e8.a, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C3188a {

    /* renamed from: a, reason: collision with root package name */
    public volatile List f43998a;

    /* renamed from: b, reason: collision with root package name */
    public volatile List f43999b;

    public final boolean a(c feature) {
        Intrinsics.d(feature, "feature");
        if (feature instanceof f) {
            return this.f43998a.contains(feature);
        }
        if (feature instanceof g) {
            return d.f44620b.contains(feature) && CollectionsKt.emptyList().contains(feature.getKey());
        }
        if (feature instanceof e) {
            return this.f43999b.contains(feature);
        }
        throw new NoWhenBranchMatchedException();
    }
}
