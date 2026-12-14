package com.checkout.components.interfaces.model.paymentsession;

import Ig.E;
import Ig.M;
import Ig.S;
import Ig.r;
import Ig.w;
import Ig.y;
import Kg.f;
import com.checkout.components.interfaces.model.rememberme.HintItem;
import io.sentry.protocol.User;
import java.lang.reflect.Constructor;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.u;
import kotlin.jvm.internal.Intrinsics;
import mi.AbstractC4307q;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00022\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000f\u001a\u00020\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, d2 = {"Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHintsJsonAdapter;", "LIg/r;", "Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;", "LIg/M;", "moshi", "<init>", "(LIg/M;)V", "", "toString", "()Ljava/lang/String;", "LIg/y;", "reader", "fromJson", "(LIg/y;)Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;", "LIg/E;", "writer", "value_", "", "toJson", "(LIg/E;Lcom/checkout/components/interfaces/model/paymentsession/AuthenticationHints;)V", "interfaces_standardRelease"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes3.dex */
public final class AuthenticationHintsJsonAdapter extends r {
    public static final int $stable = 8;

    /* renamed from: a, reason: collision with root package name */
    private final w f26146a;

    /* renamed from: b, reason: collision with root package name */
    private final r f26147b;

    /* renamed from: c, reason: collision with root package name */
    private final r f26148c;

    /* renamed from: d, reason: collision with root package name */
    private volatile Constructor f26149d;

    public AuthenticationHintsJsonAdapter(M moshi) {
        Intrinsics.d(moshi, "moshi");
        this.f26146a = w.a(User.JsonKeys.ID, "items");
        u uVar = u.f50854a;
        this.f26147b = moshi.b(String.class, uVar, User.JsonKeys.ID);
        this.f26148c = moshi.b(S.f(List.class, HintItem.class), uVar, "items");
    }

    public final String toString() {
        return AbstractC4307q.f(41, "GeneratedJsonAdapter(AuthenticationHints)");
    }

    @Override // Ig.r
    public final AuthenticationHints fromJson(y reader) {
        Intrinsics.d(reader, "reader");
        reader.D();
        String str = null;
        List list = null;
        int i10 = -1;
        while (reader.hasNext()) {
            int h6 = reader.h(this.f26146a);
            if (h6 == -1) {
                reader.j();
                reader.N();
            } else if (h6 == 0) {
                str = (String) this.f26147b.fromJson(reader);
                i10 &= -2;
            } else if (h6 == 1) {
                list = (List) this.f26148c.fromJson(reader);
                i10 &= -3;
            }
        }
        reader.F();
        if (i10 == -4) {
            return new AuthenticationHints(str, list);
        }
        Constructor constructor = this.f26149d;
        if (constructor == null) {
            constructor = AuthenticationHints.class.getDeclaredConstructor(String.class, List.class, Integer.TYPE, f.f9238c);
            this.f26149d = constructor;
            Intrinsics.c(constructor, "also(...)");
        }
        Object newInstance = constructor.newInstance(str, list, Integer.valueOf(i10), null);
        Intrinsics.c(newInstance, "newInstance(...)");
        return (AuthenticationHints) newInstance;
    }

    @Override // Ig.r
    public final void toJson(E writer, AuthenticationHints value_) {
        Intrinsics.d(writer, "writer");
        if (value_ == null) {
            throw new NullPointerException("value_ was null! Wrap in .nullSafe() to write nullable values.");
        }
        writer.b();
        writer.g(User.JsonKeys.ID);
        this.f26147b.toJson(writer, value_.getId());
        writer.g("items");
        this.f26148c.toJson(writer, value_.getItems());
        writer.e();
    }
}
