package l0;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* renamed from: l0.b, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C4121b implements Function1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f51159a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Collection f51160b;

    public /* synthetic */ C4121b(int i10, Collection collection) {
        this.f51159a = i10;
        this.f51160b = collection;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean contains;
        switch (this.f51159a) {
            case 0:
                contains = this.f51160b.contains(obj);
                break;
            case 1:
                contains = this.f51160b.contains(obj);
                break;
            default:
                contains = ((List) obj).retainAll(this.f51160b);
                break;
        }
        return Boolean.valueOf(contains);
    }
}
