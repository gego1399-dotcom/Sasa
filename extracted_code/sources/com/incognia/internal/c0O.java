package com.incognia.internal;

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class c0O extends Lambda implements Function1 {

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ Ref.ObjectRef f37013W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ AK f37014b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c0O(AK ak2, Ref.ObjectRef objectRef) {
        super(1);
        this.f37014b = ak2;
        this.f37013W = objectRef;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        String str = null;
        Cursor query = ((SQLiteDatabase) obj).query(this.f37014b.f37751W.gmP(), null, null, null, null, null, null);
        Ref.ObjectRef objectRef = this.f37013W;
        AK ak2 = this.f37014b;
        ak2.getClass();
        hJ hJVar = hJ.f37327b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        while (query.moveToNext()) {
            try {
                try {
                    String string = query.getString(query.getColumnIndexOrThrow(hJ.gmP));
                    try {
                        long j10 = query.getLong(query.getColumnIndexOrThrow("_id"));
                        long j11 = query.getLong(query.getColumnIndexOrThrow(hJ.sVU));
                        JSONObject jSONObject = new JSONObject(ICR.b(query.getString(query.getColumnIndexOrThrow(hJ.f37328f9))));
                        Long valueOf = Long.valueOf(j10);
                        String str2 = XD.f36694J;
                        arrayList.add(new xK(valueOf, string, j11, yw.b(jSONObject)));
                        str = string;
                    } catch (Throwable unused) {
                        str = string;
                        if (str != null) {
                            arrayList2.add(str);
                        }
                    }
                } catch (Throwable unused2) {
                }
            } finally {
            }
        }
        Unit unit = Unit.INSTANCE;
        query.close();
        Pair pair = new Pair(arrayList, arrayList2);
        List list = (List) pair.getFirst();
        List list2 = (List) pair.getSecond();
        if (!list2.isEmpty()) {
            ak2.f37752b.b(new x(ak2, list2));
        }
        objectRef.f50892a = list;
        return unit;
    }
}
