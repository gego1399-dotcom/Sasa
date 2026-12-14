package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.domain.models.ActivityHistoryEvent;
import h1.AbstractC3533l;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class xa extends AbstractC2797u1 {

    /* renamed from: b, reason: collision with root package name */
    private final b4 f41423b;

    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        private final String f41424a;

        /* renamed from: b, reason: collision with root package name */
        private final List f41425b;

        public a(String filePath, List data) {
            Intrinsics.d(filePath, "filePath");
            Intrinsics.d(data, "data");
            this.f41424a = filePath;
            this.f41425b = data;
        }

        public final List a() {
            return this.f41425b;
        }

        public final String b() {
            return this.f41424a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f41424a, aVar.f41424a) && Intrinsics.areEqual(this.f41425b, aVar.f41425b);
        }

        public int hashCode() {
            return this.f41425b.hashCode() + (this.f41424a.hashCode() * 31);
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder("Params(filePath=");
            sb2.append(this.f41424a);
            sb2.append(", data=");
            return AbstractC3533l.k(sb2, this.f41425b, ')');
        }
    }

    public xa(b4 logWriter) {
        Intrinsics.d(logWriter, "logWriter");
        this.f41423b = logWriter;
    }

    @Override // com.shakebugs.shake.internal.AbstractC2797u1
    public /* bridge */ /* synthetic */ Object a(Object obj) {
        a((a) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0006, code lost:
    
        if (r0 == null) goto L5;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void a(com.shakebugs.shake.internal.xa.a r3) {
        /*
            r2 = this;
            if (r3 == 0) goto L8
            java.lang.String r0 = r3.b()     // Catch: java.lang.Exception -> L25
            if (r0 != 0) goto La
        L8:
            java.lang.String r0 = ""
        La:
            if (r3 == 0) goto L12
            java.util.List r3 = r3.a()     // Catch: java.lang.Exception -> L25
            if (r3 != 0) goto L17
        L12:
            java.util.ArrayList r3 = new java.util.ArrayList     // Catch: java.lang.Exception -> L25
            r3.<init>()     // Catch: java.lang.Exception -> L25
        L17:
            java.lang.String r3 = r2.a(r3)     // Catch: java.lang.Exception -> L25
            java.io.File r1 = new java.io.File     // Catch: java.lang.Exception -> L25
            r1.<init>(r0)     // Catch: java.lang.Exception -> L25
            com.shakebugs.shake.internal.b4 r0 = r2.f41423b     // Catch: java.lang.Exception -> L25
            r0.a(r3, r1)     // Catch: java.lang.Exception -> L25
        L25:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.shakebugs.shake.internal.xa.a(com.shakebugs.shake.internal.xa$a):void");
    }

    private final String a(List list) {
        Iterator it = list.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            String str = "";
            while (it.hasNext()) {
                ActivityHistoryEvent activityHistoryEvent = (ActivityHistoryEvent) it.next();
                if (((ActivityHistoryEvent) next).getActivityHistoryEventType() != activityHistoryEvent.getActivityHistoryEventType()) {
                    str = str + '\n';
                }
                StringBuilder m = j0.f.m(str);
                m.append(activityHistoryEvent.format());
                m.append('\n');
                str = m.toString();
                next = activityHistoryEvent;
            }
            return str;
        }
        throw new UnsupportedOperationException("Empty collection can't be reduced.");
    }
}
