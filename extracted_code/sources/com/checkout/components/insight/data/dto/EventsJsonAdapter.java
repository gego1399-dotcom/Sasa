package com.checkout.components.insight.data.dto;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;
import x8.AbstractC5192a;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/insight/data/dto/EventsJsonAdapter;", "LIg/r;", "Lcom/checkout/components/insight/data/dto/Events;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "insight_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class EventsJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f25942o;

    public EventsJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a("data");
        this.f25942o = moshi.b(S.f(List.class, AbstractC5192a.class), u.f50854a, "data");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        List list = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0 && (list = (List) this.f25942o.fromJson(reader)) == null) {
                throw f.m("data_", "data", reader);
            }
        }
        reader.F();
        if (list != null) {
            return new Events(list);
        }
        throw f.g("data_", "data", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        Events events = (Events) obj;
        Intrinsics.d(writer, "writer");
        if (events == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g("data");
        this.f25942o.toJson(writer, events.f25941a);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(28, "GeneratedJsonAdapter(Events)");
    }
}
