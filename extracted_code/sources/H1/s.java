package h1;

import com.adjust.sdk.Constants;
import com.google.firebase.messaging.ServiceStarter;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class s implements Comparable {

    /* renamed from: b, reason: collision with root package name */
    public static final s f46062b;

    /* renamed from: c, reason: collision with root package name */
    public static final s f46063c;

    /* renamed from: d, reason: collision with root package name */
    public static final s f46064d;

    /* renamed from: e, reason: collision with root package name */
    public static final s f46065e;

    /* renamed from: f, reason: collision with root package name */
    public static final s f46066f;

    /* renamed from: g, reason: collision with root package name */
    public static final s f46067g;

    /* renamed from: h, reason: collision with root package name */
    public static final s f46068h;

    /* renamed from: i, reason: collision with root package name */
    public static final s f46069i;

    /* renamed from: j, reason: collision with root package name */
    public static final s f46070j;

    /* renamed from: a, reason: collision with root package name */
    public final int f46071a;

    static {
        s sVar = new s(100);
        s sVar2 = new s(200);
        s sVar3 = new s(300);
        s sVar4 = new s(Constants.MINIMAL_ERROR_STATUS_CODE);
        f46062b = sVar4;
        s sVar5 = new s(ServiceStarter.ERROR_UNKNOWN);
        f46063c = sVar5;
        s sVar6 = new s(600);
        f46064d = sVar6;
        s sVar7 = new s(700);
        s sVar8 = new s(800);
        s sVar9 = new s(900);
        f46065e = sVar3;
        f46066f = sVar4;
        f46067g = sVar5;
        f46068h = sVar6;
        f46069i = sVar7;
        f46070j = sVar8;
        CollectionsKt.listOf(sVar, sVar2, sVar3, sVar4, sVar5, sVar6, sVar7, sVar8, sVar9);
    }

    public s(int i10) {
        this.f46071a = i10;
        boolean z5 = false;
        if (1 <= i10 && i10 < 1001) {
            z5 = true;
        }
        if (z5) {
            return;
        }
        j1.a.a("Font weight can be in range [1, 1000]. Current value: " + i10);
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final int compareTo(s sVar) {
        return Intrinsics.e(this.f46071a, sVar.f46071a);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof s) {
            return this.f46071a == ((s) obj).f46071a;
        }
        return false;
    }

    public final int hashCode() {
        return this.f46071a;
    }

    public final String toString() {
        return j0.f.j(new StringBuilder("FontWeight(weight="), this.f46071a, ')');
    }
}
