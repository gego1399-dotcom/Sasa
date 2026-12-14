package M2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes3.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final long f10053a;

    /* renamed from: b, reason: collision with root package name */
    public final int f10054b;

    /* renamed from: c, reason: collision with root package name */
    public final List f10055c;

    /* renamed from: d, reason: collision with root package name */
    public final List f10056d;

    /* renamed from: e, reason: collision with root package name */
    public final List f10057e;

    /* renamed from: f, reason: collision with root package name */
    public final List f10058f;

    public a(long j10, int i10, ArrayList arrayList, List list, List list2, List list3) {
        this.f10053a = j10;
        this.f10054b = i10;
        this.f10055c = Collections.unmodifiableList(arrayList);
        this.f10056d = Collections.unmodifiableList(list);
        this.f10057e = Collections.unmodifiableList(list2);
        this.f10058f = Collections.unmodifiableList(list3);
    }
}
