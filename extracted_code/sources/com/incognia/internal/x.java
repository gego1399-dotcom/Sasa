package com.incognia.internal;

import android.database.sqlite.SQLiteDatabase;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes.dex */
public final class x extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ List f38598W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nfR f38599b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(nfR nfr, List list) {
        super(1);
        this.f38599b = nfr;
        this.f38598W = list;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f38599b.b((SQLiteDatabase) obj, this.f38598W);
        return Unit.INSTANCE;
    }
}
