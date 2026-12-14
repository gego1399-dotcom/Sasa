package com.incognia.internal;

import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* loaded from: classes4.dex */
public final class bFl extends Lambda implements Function1 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ nfR f36960b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bFl(nfR nfr) {
        super(1);
        this.f36960b = nfr;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        SQLiteDatabase sQLiteDatabase = (SQLiteDatabase) obj;
        long queryNumEntries = DatabaseUtils.queryNumEntries(sQLiteDatabase, this.f36960b.f37751W.gmP()) / 2;
        nfR nfr = this.f36960b;
        ArrayList arrayList = new ArrayList();
        Cursor rawQuery = sQLiteDatabase.rawQuery("SELECT " + nfr.f37751W.sVU() + " FROM " + nfr.f37751W.gmP() + " ORDER BY " + nfr.f37751W.W() + " ASC LIMIT ?;", new String[]{String.valueOf(queryNumEntries)});
        try {
            int columnIndexOrThrow = rawQuery.getColumnIndexOrThrow(nfr.f37751W.sVU());
            while (rawQuery.moveToNext()) {
                arrayList.add(rawQuery.getString(columnIndexOrThrow));
            }
            Unit unit = Unit.INSTANCE;
            rawQuery.close();
            if (!arrayList.isEmpty()) {
                sQLiteDatabase.execSQL("DELETE FROM " + nfr.f37751W.gmP() + " WHERE " + nfr.f37751W.sVU() + " IN (" + CollectionsKt.T(arrayList, ",", null, null, bxC.f37009b, 30) + ");", arrayList.toArray(new String[0]));
            }
            return unit;
        } finally {
        }
    }
}
