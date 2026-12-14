package a1;

import java.util.Comparator;
import kotlin.Pair;
import z0.C5365c;

/* renamed from: a1.f, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C1106f implements Comparator {

    /* renamed from: b, reason: collision with root package name */
    public static final C1106f f19621b = new C1106f(0);

    /* renamed from: c, reason: collision with root package name */
    public static final C1106f f19622c = new C1106f(1);

    /* renamed from: d, reason: collision with root package name */
    public static final C1106f f19623d = new C1106f(2);

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f19624a;

    public /* synthetic */ C1106f(int i10) {
        this.f19624a = i10;
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        switch (this.f19624a) {
            case 0:
                C5365c h6 = ((C1117q) obj).h();
                C5365c h10 = ((C1117q) obj2).h();
                int compare = Float.compare(h6.f58660a, h10.f58660a);
                if (compare != 0) {
                    return compare;
                }
                int compare2 = Float.compare(h6.f58661b, h10.f58661b);
                if (compare2 != 0) {
                    return compare2;
                }
                int compare3 = Float.compare(h6.f58663d, h10.f58663d);
                return compare3 != 0 ? compare3 : Float.compare(h6.f58662c, h10.f58662c);
            case 1:
                C5365c h11 = ((C1117q) obj).h();
                C5365c h12 = ((C1117q) obj2).h();
                int compare4 = Float.compare(h12.f58662c, h11.f58662c);
                if (compare4 != 0) {
                    return compare4;
                }
                int compare5 = Float.compare(h11.f58661b, h12.f58661b);
                if (compare5 != 0) {
                    return compare5;
                }
                int compare6 = Float.compare(h11.f58663d, h12.f58663d);
                return compare6 != 0 ? compare6 : Float.compare(h12.f58660a, h11.f58660a);
            default:
                Pair pair = (Pair) obj;
                Pair pair2 = (Pair) obj2;
                int compare7 = Float.compare(((C5365c) pair.getFirst()).f58661b, ((C5365c) pair2.getFirst()).f58661b);
                return compare7 != 0 ? compare7 : Float.compare(((C5365c) pair.getFirst()).f58663d, ((C5365c) pair2.getFirst()).f58663d);
        }
    }
}
