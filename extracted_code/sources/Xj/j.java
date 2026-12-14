package Xj;

import java.util.Set;
import kotlin.LazyKt;
import kotlin.collections.ArraysKt;
import zk.C5435f;

/* loaded from: classes.dex */
public enum j {
    BOOLEAN("Boolean"),
    CHAR("Char"),
    BYTE("Byte"),
    SHORT("Short"),
    INT("Int"),
    FLOAT("Float"),
    LONG("Long"),
    DOUBLE("Double");


    /* renamed from: a, reason: collision with root package name */
    public final C5435f f18414a;

    /* renamed from: b, reason: collision with root package name */
    public final C5435f f18415b;

    /* renamed from: c, reason: collision with root package name */
    public final Object f18416c;

    /* renamed from: d, reason: collision with root package name */
    public final Object f18417d;

    /* renamed from: e, reason: collision with root package name */
    public static final Set f18406e = ArraysKt.o0(new j[]{CHAR, BYTE, SHORT, INT, FLOAT, LONG, DOUBLE});

    j(String str) {
        this.f18414a = C5435f.e(str);
        this.f18415b = C5435f.e(str.concat("Array"));
        kotlin.j jVar = kotlin.j.f50883a;
        this.f18416c = LazyKt.a(jVar, new i(this, 1));
        this.f18417d = LazyKt.a(jVar, new i(this, 0));
    }
}
