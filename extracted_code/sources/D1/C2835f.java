package d1;

import java.util.Comparator;

/* renamed from: d1.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C2835f implements Comparator {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f41671a;

    public /* synthetic */ C2835f(int i10) {
        this.f41671a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f41671a) {
        }
        return P4.y.D(Integer.valueOf(((C2834e) obj).f41668b), Integer.valueOf(((C2834e) obj2).f41668b));
    }
}
