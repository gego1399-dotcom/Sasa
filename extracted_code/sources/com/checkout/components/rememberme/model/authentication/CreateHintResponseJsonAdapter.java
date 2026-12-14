package com.checkout.components.rememberme.model.authentication;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import io.sentry.protocol.User;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lcom/checkout/components/rememberme/model/authentication/CreateHintResponseJsonAdapter;", "LIg/r;", "Lcom/checkout/components/rememberme/model/authentication/CreateHintResponse;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "rememberme_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class CreateHintResponseJsonAdapter extends r {
    public final w n;

    /* renamed from: o, reason: collision with root package name */
    public final r f26424o;

    /* renamed from: p, reason: collision with root package name */
    public final r f26425p;

    public CreateHintResponseJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.n = w.a(User.JsonKeys.ID, "items");
        u uVar = u.f50854a;
        this.f26424o = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f26425p = moshi.b(S.f(List.class, HintItem.class), uVar, "items");
    }

    @Override // Ig.r
    public final Object fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        List list = null;
        while (reader.hasNext()) {
            int h6 = reader.h(this.n);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f26424o.fromJson(reader);
                if (str == null) {
                    throw f.m(User.JsonKeys.ID, User.JsonKeys.ID, reader);
                }
            } else if (h6 == 1 && (list = (List) this.f26425p.fromJson(reader)) == null) {
                throw f.m("items", "items", reader);
            }
        }
        reader.F();
        if (str == null) {
            throw f.g(User.JsonKeys.ID, User.JsonKeys.ID, reader);
        }
        if (list != null) {
            return new CreateHintResponse(str, list);
        }
        throw f.g("items", "items", reader);
    }

    @Override // Ig.r
    public final void toJson(E writer, Object obj) {
        CreateHintResponse createHintResponse = (CreateHintResponse) obj;
        Intrinsics.d(writer, "writer");
        if (createHintResponse == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        this.f26424o.toJson(writer, createHintResponse.f26422a);
        writer.g("items");
        this.f26425p.toJson(writer, createHintResponse.f26423b);
        writer.e();
    }

    public final String toString() {
        return AbstractC4307q.f(40, "GeneratedJsonAdapter(CreateHintResponse)");
    }
}
