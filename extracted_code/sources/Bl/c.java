package bl;

import P4.y;
import java.util.concurrent.TimeUnit;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: b, reason: collision with root package name */
    public static final c f23219b;

    /* renamed from: c, reason: collision with root package name */
    public static final c f23220c;

    /* renamed from: d, reason: collision with root package name */
    public static final c f23221d;

    /* renamed from: e, reason: collision with root package name */
    public static final c f23222e;

    /* renamed from: f, reason: collision with root package name */
    public static final c f23223f;

    /* renamed from: g, reason: collision with root package name */
    public static final c f23224g;

    /* renamed from: h, reason: collision with root package name */
    public static final c f23225h;

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ c[] f23226i;

    /* renamed from: a, reason: collision with root package name */
    public final TimeUnit f23227a;

    static {
        c cVar = new c("NANOSECONDS", 0, TimeUnit.NANOSECONDS);
        f23219b = cVar;
        c cVar2 = new c("MICROSECONDS", 1, TimeUnit.MICROSECONDS);
        f23220c = cVar2;
        c cVar3 = new c("MILLISECONDS", 2, TimeUnit.MILLISECONDS);
        f23221d = cVar3;
        c cVar4 = new c("SECONDS", 3, TimeUnit.SECONDS);
        f23222e = cVar4;
        c cVar5 = new c("MINUTES", 4, TimeUnit.MINUTES);
        f23223f = cVar5;
        c cVar6 = new c("HOURS", 5, TimeUnit.HOURS);
        f23224g = cVar6;
        c cVar7 = new c("DAYS", 6, TimeUnit.DAYS);
        f23225h = cVar7;
        c[] cVarArr = {cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7};
        f23226i = cVarArr;
        y.P(cVarArr);
    }

    public c(String str, int i10, TimeUnit timeUnit) {
        this.f23227a = timeUnit;
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f23226i.clone();
    }
}
