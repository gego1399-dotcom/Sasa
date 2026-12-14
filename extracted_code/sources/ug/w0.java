package ug;

import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f55813a;

    /* renamed from: b, reason: collision with root package name */
    public final String f55814b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f55815c;

    /* renamed from: d, reason: collision with root package name */
    public final Long f55816d;

    /* renamed from: e, reason: collision with root package name */
    public final List f55817e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f55818f;

    /* renamed from: g, reason: collision with root package name */
    public final List f55819g;

    /* renamed from: h, reason: collision with root package name */
    public final Long f55820h;

    /* renamed from: i, reason: collision with root package name */
    public final Long f55821i;

    public /* synthetic */ w0(String str, String str2, Boolean bool, Long l10, Long l11) {
        this(str, str2, bool, null, null, null, null, l10, l11);
    }

    public final List a() {
        return CollectionsKt.listOf(this.f55813a, this.f55814b, this.f55815c, this.f55816d, this.f55817e, this.f55818f, this.f55819g, this.f55820h, this.f55821i);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !Intrinsics.areEqual(obj.getClass(), w0.class)) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        w0 w0Var = (w0) obj;
        return r0.r.f(this.f55813a, w0Var.f55813a) && r0.r.f(this.f55814b, w0Var.f55814b) && r0.r.f(this.f55815c, w0Var.f55815c) && r0.r.f(this.f55816d, w0Var.f55816d) && r0.r.f(this.f55817e, w0Var.f55817e) && r0.r.f(this.f55818f, w0Var.f55818f) && r0.r.f(this.f55819g, w0Var.f55819g) && r0.r.f(this.f55820h, w0Var.f55820h) && r0.r.f(this.f55821i, w0Var.f55821i);
    }

    public final int hashCode() {
        return r0.r.g(this.f55821i) + ((r0.r.g(this.f55820h) + ((r0.r.g(this.f55819g) + ((r0.r.g(this.f55818f) + ((r0.r.g(this.f55817e) + ((r0.r.g(this.f55816d) + ((r0.r.g(this.f55815c) + ((r0.r.g(this.f55814b) + ((r0.r.g(this.f55813a) + (w0.class.hashCode() * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31)) * 31);
    }

    public final String toString() {
        return "UniversalBleScanResult(deviceId=" + this.f55813a + ", name=" + this.f55814b + ", isPaired=" + this.f55815c + ", rssi=" + this.f55816d + ", manufacturerDataList=" + this.f55817e + ", serviceData=" + this.f55818f + ", services=" + this.f55819g + ", timestamp=" + this.f55820h + ", timestampMicroseconds=" + this.f55821i + ')';
    }

    public w0(String str, String str2, Boolean bool, Long l10, List list, Map map, List list2, Long l11, Long l12) {
        this.f55813a = str;
        this.f55814b = str2;
        this.f55815c = bool;
        this.f55816d = l10;
        this.f55817e = list;
        this.f55818f = map;
        this.f55819g = list2;
        this.f55820h = l11;
        this.f55821i = l12;
    }
}
