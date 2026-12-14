package com.incognia.internal;

import bg.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* loaded from: classes.dex */
public final class kT {
    public long PqK;

    /* renamed from: W, reason: collision with root package name */
    public final pl2 f37552W;

    /* renamed from: b, reason: collision with root package name */
    public final zO f37553b;

    /* renamed from: f9, reason: collision with root package name */
    public final bt1 f37554f9;
    public final long sVU = 1000;
    public final ConcurrentHashMap gmP = new ConcurrentHashMap();

    /* renamed from: J, reason: collision with root package name */
    public final AtomicLong f37550J = new AtomicLong(0);

    /* renamed from: V, reason: collision with root package name */
    public final AtomicBoolean f37551V = new AtomicBoolean(false);

    public kT(zO zOVar, pl2 pl2Var, bt1 bt1Var) {
        this.f37553b = zOVar;
        this.f37552W = pl2Var;
        this.f37554f9 = bt1Var;
        try {
            Result.Companion companion = Result.INSTANCE;
            W();
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final String J(String str) {
        String b7;
        return (this.f37554f9 == null || (b7 = U9J.b(str)) == null) ? str : b7;
    }

    public final void W() {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (this.f37553b.W()) {
            LinkedHashMap sVU = this.f37553b.sVU();
            if (sVU != null) {
                for (Map.Entry entry : sVU.entrySet()) {
                    this.gmP.put((String) entry.getKey(), (String) entry.getValue());
                }
            }
            m66constructorimpl = Result.m66constructorimpl(Unit.INSTANCE);
            if (Result.m69exceptionOrNullimpl(m66constructorimpl) != null) {
                this.gmP.clear();
                this.f37553b.b();
            }
        }
    }

    public final void b(String str, Object obj) {
        try {
            Result.Companion companion = Result.INSTANCE;
            String J10 = J(str);
            String obj2 = obj != null ? obj.toString() : null;
            if (this.f37554f9 != null) {
                String W5 = obj2 != null ? ICR.W(obj2) : null;
                if (W5 != null) {
                    obj2 = W5;
                }
            }
            if (obj2 == null) {
                this.gmP.remove(J10);
            } else {
                this.gmP.put(J10, obj2);
            }
            this.f37550J.incrementAndGet();
            sVU();
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void f9() {
        try {
            Result.Companion companion = Result.INSTANCE;
            this.gmP.clear();
            this.f37550J.incrementAndGet();
            sVU();
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final String gmP(String str) {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            String str2 = (String) this.gmP.get(J(str));
            if (this.f37554f9 != null) {
                String b7 = str2 != null ? ICR.b(str2) : null;
                if (b7 != null) {
                    str2 = b7;
                }
            }
            m66constructorimpl = Result.m66constructorimpl(str2);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m72isFailureimpl(m66constructorimpl) ? null : m66constructorimpl);
    }

    public final void sVU() {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (this.f37551V.compareAndSet(false, true)) {
                this.f37552W.b(this.sVU, new a(20, this));
            }
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final Long sVU(String str) {
        Object m66constructorimpl;
        String str2;
        String b7;
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            str2 = (String) this.gmP.get(J(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (str2 != null) {
            if (this.f37554f9 != null && (b7 = ICR.b(str2)) != null) {
                str2 = b7;
            }
            Long p1 = kotlin.text.p.p1(str2);
            if (p1 == null) {
                b(str);
            }
            m66constructorimpl = Result.m66constructorimpl(p1);
            if (Result.m69exceptionOrNullimpl(m66constructorimpl) == null) {
                obj = m66constructorimpl;
            } else {
                b(str);
            }
            return (Long) obj;
        }
        return (Long) obj;
    }

    public final Integer f9(String str) {
        Object m66constructorimpl;
        String str2;
        String b7;
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            str2 = (String) this.gmP.get(J(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (str2 != null) {
            if (this.f37554f9 != null && (b7 = ICR.b(str2)) != null) {
                str2 = b7;
            }
            Integer o12 = kotlin.text.p.o1(str2);
            if (o12 == null) {
                b(str);
            }
            m66constructorimpl = Result.m66constructorimpl(o12);
            if (Result.m69exceptionOrNullimpl(m66constructorimpl) == null) {
                obj = m66constructorimpl;
            } else {
                b(str);
            }
            return (Integer) obj;
        }
        return (Integer) obj;
    }

    public final Boolean W(String str) {
        Object m66constructorimpl;
        String str2;
        Object m66constructorimpl2;
        String b7;
        Object obj = null;
        try {
            Result.Companion companion = Result.INSTANCE;
            str2 = (String) this.gmP.get(J(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (str2 != null) {
            if (this.f37554f9 != null && (b7 = ICR.b(str2)) != null) {
                str2 = b7;
            }
            try {
                m66constructorimpl2 = Result.m66constructorimpl(StringsKt.f2(str2));
            } catch (Throwable th3) {
                Result.Companion companion3 = Result.INSTANCE;
                m66constructorimpl2 = Result.m66constructorimpl(ResultKt.createFailure(th3));
            }
            if (Result.m72isFailureimpl(m66constructorimpl2)) {
                m66constructorimpl2 = null;
            }
            Boolean bool = (Boolean) m66constructorimpl2;
            if (bool == null) {
                b(str);
            }
            m66constructorimpl = Result.m66constructorimpl(bool);
            if (Result.m69exceptionOrNullimpl(m66constructorimpl) == null) {
                obj = m66constructorimpl;
            } else {
                b(str);
            }
            return (Boolean) obj;
        }
        return (Boolean) obj;
    }

    public final void b(String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            this.gmP.remove(J(str));
            this.f37550J.incrementAndGet();
            sVU();
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final void b(String str, Object obj, Function1 function1) {
        try {
            Result.Companion companion = Result.INSTANCE;
            if (obj == null) {
                b(str);
            } else {
                b(str, ((JSONObject) function1.invoke(obj)).toString());
            }
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public final s8 b() {
        Object m66constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(this.f37553b.f9());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m72isFailureimpl(m66constructorimpl)) {
            m66constructorimpl = null;
        }
        return (s8) m66constructorimpl;
    }

    public final void b(List list) {
        int collectionSizeOrDefault;
        try {
            Result.Companion companion = Result.INSTANCE;
            collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10);
            ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(J((String) it.next()));
            }
            ArrayList arrayList2 = new ArrayList();
            int size = arrayList.size();
            int i10 = 0;
            int i11 = 0;
            while (i11 < size) {
                Object obj = arrayList.get(i11);
                i11++;
                if (this.gmP.keySet().contains((String) obj)) {
                    arrayList2.add(obj);
                }
            }
            int size2 = arrayList2.size();
            while (i10 < size2) {
                Object obj2 = arrayList2.get(i10);
                i10++;
                this.gmP.remove((String) obj2);
            }
            if (!arrayList2.isEmpty()) {
                this.f37550J.incrementAndGet();
                sVU();
            }
            Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
    }

    public static final void b(kT kTVar) {
        Object m66constructorimpl;
        kTVar.f37551V.set(false);
        long j10 = kTVar.f37550J.get();
        if (j10 == kTVar.PqK) {
            return;
        }
        try {
            Result.Companion companion = Result.INSTANCE;
            kTVar.f37553b.b(kotlin.collections.y.y(kTVar.gmP));
            m66constructorimpl = Result.m66constructorimpl(Unit.INSTANCE);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        Result.m69exceptionOrNullimpl(m66constructorimpl);
        kTVar.PqK = j10;
    }

    public final Object b(Function1 function1, String str) {
        Object m66constructorimpl;
        String str2;
        Object m66constructorimpl2;
        String b7;
        try {
            Result.Companion companion = Result.INSTANCE;
            str2 = (String) this.gmP.get(J(str));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            m66constructorimpl = Result.m66constructorimpl(ResultKt.createFailure(th2));
        }
        if (str2 == null) {
            return null;
        }
        if (this.f37554f9 != null && (b7 = ICR.b(str2)) != null) {
            str2 = b7;
        }
        try {
            m66constructorimpl2 = Result.m66constructorimpl(function1.invoke(new JSONObject(str2)));
        } catch (Throwable th3) {
            Result.Companion companion3 = Result.INSTANCE;
            m66constructorimpl2 = Result.m66constructorimpl(ResultKt.createFailure(th3));
        }
        if (Result.m72isFailureimpl(m66constructorimpl2)) {
            m66constructorimpl2 = null;
        }
        if (m66constructorimpl2 == null) {
            b(str);
        }
        m66constructorimpl = Result.m66constructorimpl(m66constructorimpl2);
        if (Result.m69exceptionOrNullimpl(m66constructorimpl) == null) {
            return m66constructorimpl;
        }
        b(str);
        return null;
    }
}
