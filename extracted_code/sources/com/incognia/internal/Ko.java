package com.incognia.internal;

import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

/* loaded from: classes.dex */
public final class Ko extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f35811b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public Ko(s sVar) {
        super(1);
        this.f35811b = sVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        this.f35811b.f50898a = DatabaseUtils.queryNumEntries((SQLiteDatabase) obj, hJ.f37326W) == 0;
        return Unit.INSTANCE;
    }
}
