package com.oppwa.mobile.connect.provider.parser.transaction;

import com.oppwa.mobile.connect.provider.model.response.transaction.Redirect;
import java.lang.reflect.Type;
import java.util.function.Predicate;

/* loaded from: classes4.dex */
public final /* synthetic */ class j implements Predicate {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f39880a;

    public /* synthetic */ j(int i10) {
        this.f39880a = i10;
    }

    @Override // java.util.function.Predicate
    public final boolean test(Object obj) {
        boolean a2;
        boolean a10;
        switch (this.f39880a) {
            case 0:
                a2 = a.a((Type[]) obj);
                return a2;
            default:
                a10 = d.a((Redirect.Parameter) obj);
                return a10;
        }
    }
}
