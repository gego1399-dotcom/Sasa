package qb;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public static final c f54364a;

    /* renamed from: b, reason: collision with root package name */
    public static final c f54365b;

    /* renamed from: c, reason: collision with root package name */
    public static final c f54366c;

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ c[] f54367d;

    static {
        c cVar = new c("NETWORK_UNMETERED", 0);
        f54364a = cVar;
        c cVar2 = new c("DEVICE_IDLE", 1);
        f54365b = cVar2;
        c cVar3 = new c("DEVICE_CHARGING", 2);
        f54366c = cVar3;
        f54367d = new c[]{cVar, cVar2, cVar3};
    }

    public static c valueOf(String str) {
        return (c) Enum.valueOf(c.class, str);
    }

    public static c[] values() {
        return (c[]) f54367d.clone();
    }
}
