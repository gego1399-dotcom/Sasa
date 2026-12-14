package com.google.android.gms.common.internal;

import A.B;
import Rh.C;
import android.accounts.Account;
import android.content.Context;
import android.view.View;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import pc.C4579a;
import y.C5264g;

/* loaded from: classes.dex */
public final class ClientSettings {

    /* renamed from: a, reason: collision with root package name */
    public final Account f29010a;

    /* renamed from: b, reason: collision with root package name */
    public final Set f29011b;

    /* renamed from: c, reason: collision with root package name */
    public final Set f29012c;

    /* renamed from: d, reason: collision with root package name */
    public final Map f29013d;

    /* renamed from: e, reason: collision with root package name */
    public final int f29014e;

    /* renamed from: f, reason: collision with root package name */
    public final View f29015f;

    /* renamed from: g, reason: collision with root package name */
    public final String f29016g;

    /* renamed from: h, reason: collision with root package name */
    public final String f29017h;

    /* renamed from: i, reason: collision with root package name */
    public final C4579a f29018i;

    /* renamed from: j, reason: collision with root package name */
    public Integer f29019j;

    public static final class Builder {

        /* renamed from: a, reason: collision with root package name */
        public C5264g f29020a;

        /* renamed from: b, reason: collision with root package name */
        public String f29021b;

        /* renamed from: c, reason: collision with root package name */
        public String f29022c;

        public ClientSettings build() {
            return new ClientSettings(null, this.f29020a, null, 0, null, this.f29021b, this.f29022c, C4579a.f53954a, 0);
        }

        public Builder setRealClientPackageName(String str) {
            this.f29021b = str;
            return this;
        }
    }

    public ClientSettings(Account account, Set<Scope> set, Map<Api<?>, Object> map, int i10, View view, String str, String str2, C4579a c4579a) {
        this(account, set, map, i10, view, str, str2, c4579a, 0);
    }

    public static ClientSettings createDefault(Context context) {
        return new com.google.android.gms.common.api.a(context).a();
    }

    public Account getAccount() {
        return this.f29010a;
    }

    @Deprecated
    public String getAccountName() {
        Account account = this.f29010a;
        if (account != null) {
            return account.name;
        }
        return null;
    }

    public Account getAccountOrDefault() {
        Account account = this.f29010a;
        return account != null ? account : new Account("<<default account>>", AccountType.GOOGLE);
    }

    public Set<Scope> getAllRequestedScopes() {
        return this.f29012c;
    }

    public Set<Scope> getApplicableScopes(Api<?> api) {
        B.u(this.f29013d.get(api));
        return this.f29011b;
    }

    public int getGravityForPopups() {
        return this.f29014e;
    }

    public String getRealClientPackageName() {
        return this.f29016g;
    }

    public Set<Scope> getRequiredScopes() {
        return this.f29011b;
    }

    public View getViewForPopups() {
        return this.f29015f;
    }

    public ClientSettings(Account account, Set set, Map map, int i10, View view, String str, String str2, C4579a c4579a, int i11) {
        this.f29010a = account;
        Set unmodifiableSet = set == null ? Collections.EMPTY_SET : Collections.unmodifiableSet(set);
        this.f29011b = unmodifiableSet;
        map = map == null ? Collections.EMPTY_MAP : map;
        this.f29013d = map;
        this.f29015f = view;
        this.f29014e = i10;
        this.f29016g = str;
        this.f29017h = str2;
        this.f29018i = c4579a == null ? C4579a.f53954a : c4579a;
        HashSet hashSet = new HashSet(unmodifiableSet);
        Iterator it = map.values().iterator();
        if (it.hasNext()) {
            throw C.h(it);
        }
        this.f29012c = Collections.unmodifiableSet(hashSet);
    }
}
