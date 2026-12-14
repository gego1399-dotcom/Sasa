package com.incognia.internal;

import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import io.sentry.SentryOptions;
import java.io.File;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.s;

/* loaded from: classes.dex */
public final class VZP extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ nfR f36576W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ s f36577b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VZP(s sVar, nfR nfr) {
        super(1);
        this.f36577b = sVar;
        this.f36576W = nfr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        boolean z5;
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        s sVar = this.f36577b;
        long queryNumEntries = DatabaseUtils.queryNumEntries(sQLiteDatabase, this.f36576W.f37751W.gmP());
        this.f36576W.getClass();
        if (queryNumEntries < 500) {
            long length = new File(sQLiteDatabase.getPath()).length();
            this.f36576W.getClass();
            if (length < SentryOptions.MAX_EVENT_SIZE_BYTES) {
                z5 = false;
                sVar.f50898a = z5;
                return Unit.INSTANCE;
            }
        }
        z5 = true;
        sVar.f50898a = z5;
        return Unit.INSTANCE;
    }
}
