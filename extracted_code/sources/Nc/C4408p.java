package nc;

import com.google.android.gms.common.internal.Preconditions;

/* renamed from: nc.p, reason: case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C4408p {

    /* renamed from: a, reason: collision with root package name */
    public final String f52771a;

    /* renamed from: b, reason: collision with root package name */
    public final String f52772b;

    /* renamed from: c, reason: collision with root package name */
    public final long f52773c;

    /* renamed from: d, reason: collision with root package name */
    public final long f52774d;

    /* renamed from: e, reason: collision with root package name */
    public final long f52775e;

    /* renamed from: f, reason: collision with root package name */
    public final long f52776f;

    /* renamed from: g, reason: collision with root package name */
    public final long f52777g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f52778h;

    /* renamed from: i, reason: collision with root package name */
    public final Long f52779i;

    /* renamed from: j, reason: collision with root package name */
    public final Long f52780j;

    /* renamed from: k, reason: collision with root package name */
    public final Boolean f52781k;

    public C4408p(String str, String str2, long j10, long j11, long j12, long j13, long j14, Long l10, Long l11, Long l12, Boolean bool) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkArgument(j10 >= 0);
        Preconditions.checkArgument(j11 >= 0);
        Preconditions.checkArgument(j12 >= 0);
        Preconditions.checkArgument(j14 >= 0);
        this.f52771a = str;
        this.f52772b = str2;
        this.f52773c = j10;
        this.f52774d = j11;
        this.f52775e = j12;
        this.f52776f = j13;
        this.f52777g = j14;
        this.f52778h = l10;
        this.f52779i = l11;
        this.f52780j = l12;
        this.f52781k = bool;
    }

    public final C4408p a(long j10) {
        return new C4408p(this.f52771a, this.f52772b, this.f52773c, this.f52774d, this.f52775e, j10, this.f52777g, this.f52778h, this.f52779i, this.f52780j, this.f52781k);
    }

    public final C4408p b(Long l10, Long l11, Boolean bool) {
        return new C4408p(this.f52771a, this.f52772b, this.f52773c, this.f52774d, this.f52775e, this.f52776f, this.f52777g, this.f52778h, l10, l11, bool);
    }
}
