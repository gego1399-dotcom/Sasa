package com.incognia.internal;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.s;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* loaded from: classes4.dex */
public final class bUd extends Lambda implements Function1 {

    /* renamed from: J, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f36972J;
    public final /* synthetic */ ArrayList PqK;

    /* renamed from: W, reason: collision with root package name */
    public final /* synthetic */ StringBuilder f36973W;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ lrk f36974b;

    /* renamed from: f9, reason: collision with root package name */
    public final /* synthetic */ W2t f36975f9;
    public final /* synthetic */ Ref.ObjectRef gmP;
    public final /* synthetic */ s sVU;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bUd(lrk lrkVar, StringBuilder sb2, W2t w2t, s sVar, Ref.ObjectRef objectRef, StringBuilder sb3, ArrayList arrayList) {
        super(1);
        this.f36974b = lrkVar;
        this.f36973W = sb2;
        this.f36975f9 = w2t;
        this.sVU = sVar;
        this.gmP = objectRef;
        this.f36972J = sb3;
        this.PqK = arrayList;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        List<String> groupValues;
        List<String> groupValues2;
        String str;
        int collectionSizeOrDefault;
        String str2 = (String) obj;
        if (this.f36974b.f37650W) {
            StringBuilder sb2 = this.f36973W;
            sb2.append(str2);
            sb2.append('\n');
        }
        String str3 = null;
        r8 = null;
        r8 = null;
        Long l10 = null;
        str3 = null;
        if (this.f36974b.f37652f9.a(str2)) {
            MatchResult find$default = Regex.find$default(this.f36974b.f37652f9, str2, 0, 2, null);
            if (find$default != null) {
                W2t w2t = this.f36975f9;
                MatchResult.Destructured destructured = find$default.getDestructured();
                String str4 = destructured.getMatch().getGroupValues().get(1);
                String str5 = destructured.getMatch().getGroupValues().get(2);
                String str6 = destructured.getMatch().getGroupValues().get(3);
                w2t.f36620b = Long.valueOf(Long.parseLong(str4));
                TimeZone timeZone = TimeZone.getTimeZone("GMT" + str6);
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat(lrk.f37647n9, Locale.US);
                simpleDateFormat.setTimeZone(timeZone);
                Date parse = simpleDateFormat.parse(StringsKt.g2(str5).toString());
                w2t.f36619W = parse != null ? Long.valueOf(parse.getTime()) : null;
                w2t.f36621f9 = timeZone.getID();
            }
        } else {
            String str7 = lrk.f37646Y;
            if (kotlin.text.p.m1(str2, str7, false)) {
                this.f36975f9.sVU = StringsKt.g2(StringsKt.N1(str2, str7)).toString();
            } else {
                String str8 = lrk.f37644P;
                if (kotlin.text.p.m1(str2, str8, false)) {
                    this.f36975f9.gmP = StringsKt.h2(StringsKt.X1(str2, str8, str2), ' ', '\'');
                } else {
                    String str9 = lrk.f37643L;
                    if (kotlin.text.p.m1(str2, str9, false)) {
                        this.f36975f9.f36616J = StringsKt.h2(StringsKt.X1(str2, str9, str2), ' ', '\'');
                    } else {
                        String str10 = lrk.FL;
                        if (kotlin.text.p.m1(str2, str10, false)) {
                            this.f36975f9.PqK = StringsKt.g2(StringsKt.X1(str2, str10, str2)).toString();
                        } else {
                            String str11 = lrk.ar;
                            try {
                                if (StringsKt.w1(str2, str11, false)) {
                                    List Q12 = StringsKt.Q1((String) StringsKt.Q1(StringsKt.g2((String) StringsKt.Q1((CharSequence) StringsKt.Q1(str2, new String[]{str11}, 0, 6).get(1), new String[]{";"}, 0, 6).get(0)).toString(), new String[]{","}, 0, 6).get(1), new String[]{"/"}, 0, 6);
                                    collectionSizeOrDefault = CollectionsKt__IterablesKt.collectionSizeOrDefault(Q12, 10);
                                    ArrayList arrayList = new ArrayList(collectionSizeOrDefault);
                                    Iterator it = Q12.iterator();
                                    while (it.hasNext()) {
                                        arrayList.add(Long.valueOf(Long.parseLong(StringsKt.O1(StringsKt.g2((String) it.next()).toString(), lrk.a2F))));
                                    }
                                    if (!arrayList.isEmpty()) {
                                        this.f36975f9.f36618V = Long.valueOf(((Number) arrayList.get(1)).longValue() - ((Number) arrayList.get(0)).longValue());
                                    }
                                } else if (this.f36974b.f37649V.c(str2)) {
                                    this.f36975f9.olU = Long.valueOf(Long.parseLong(StringsKt.O1(StringsKt.g2(StringsKt.X1(str2, lrk.f37642H, str2)).toString(), lrk.a2F)));
                                } else {
                                    String str12 = lrk.H02;
                                    if (kotlin.text.p.m1(str2, str12, false)) {
                                        this.f36975f9.f36617R = Long.valueOf(Long.parseLong(StringsKt.O1(StringsKt.g2(StringsKt.X1(str2, str12, str2)).toString(), lrk.a2F)));
                                    } else if (this.f36974b.sVU.a(str2)) {
                                        MatchResult find$default2 = Regex.find$default(this.f36974b.sVU, str2, 0, 2, null);
                                        if (find$default2 != null && (groupValues2 = find$default2.getGroupValues()) != null && (str = groupValues2.get(1)) != null) {
                                            l10 = kotlin.text.p.p1(str);
                                        }
                                        this.f36975f9.IB = l10;
                                    } else if (kotlin.text.p.m1(str2, "\"", false)) {
                                        if (this.sVU.f50898a) {
                                            zu0 zu0Var = (zu0) this.gmP.f50892a;
                                            String obj2 = StringsKt.i2(this.f36972J.toString()).toString();
                                            zu0Var.getClass();
                                            ECc eCc = new ECc(zu0Var.f38781b, zu0Var.f38780W, zu0Var.f38782f9, zu0Var.sVU, zu0Var.gmP, obj2, zu0Var.f38778J, zu0Var.PqK, zu0Var.f38779V);
                                            if (eCc.b()) {
                                                this.PqK.add(eCc);
                                            }
                                            StringBuilder sb3 = this.f36972J;
                                            Intrinsics.d(sb3, "<this>");
                                            sb3.setLength(0);
                                            this.gmP.f50892a = new zu0();
                                        }
                                        MatchResult find$default3 = Regex.find$default(this.f36974b.gmP, str2, 0, 2, null);
                                        if (find$default3 != null) {
                                            Ref.ObjectRef objectRef = this.gmP;
                                            s sVar = this.sVU;
                                            MatchResult.Destructured destructured2 = find$default3.getDestructured();
                                            String str13 = destructured2.getMatch().getGroupValues().get(1);
                                            String str14 = destructured2.getMatch().getGroupValues().get(2);
                                            String str15 = destructured2.getMatch().getGroupValues().get(3);
                                            String str16 = destructured2.getMatch().getGroupValues().get(4);
                                            String str17 = destructured2.getMatch().getGroupValues().get(5);
                                            zu0 zu0Var2 = (zu0) objectRef.f50892a;
                                            zu0Var2.f38781b = str13;
                                            zu0Var2.f38780W = Integer.valueOf(Integer.parseInt(str15));
                                            zu0Var2.f38782f9 = Boolean.valueOf(str14.length() > 0);
                                            zu0Var2.sVU = Long.valueOf(Long.parseLong(str16));
                                            Lazy lazy = zJO.f38728W;
                                            zu0Var2.f38779V = StringsKt.w1(str13, "ibgnd-", true) ? Kj1.f35807f9 : StringsKt.w1(str13, "main", true) ? Q9.f36280f9 : Cz7.f35292f9;
                                            Lazy lazy2 = RuF.f36359W;
                                            zu0Var2.f38778J = NPn.b(str17);
                                            sVar.f50898a = true;
                                        }
                                    } else if (this.sVU.f50898a && this.f36974b.f37648J.a(str2)) {
                                        MatchResult find$default4 = Regex.find$default(this.f36974b.f37648J, str2, 0, 2, null);
                                        zu0 zu0Var3 = (zu0) this.gmP.f50892a;
                                        if (find$default4 != null && (groupValues = find$default4.getGroupValues()) != null) {
                                            str3 = groupValues.get(1);
                                        }
                                        zu0Var3.gmP = str3;
                                    } else if (this.sVU.f50898a && StringsKt.w1(str2, lrk.jgi, false)) {
                                        ((zu0) this.gmP.f50892a).PqK = al.m.p2(al.m.n2(Regex.b(this.f36974b.PqK, str2), zJn.f38730b));
                                    } else if (this.sVU.f50898a && (kotlin.text.p.m1(str2, "  at ", false) || kotlin.text.p.m1(str2, "  - ", false))) {
                                        StringBuilder sb4 = this.f36972J;
                                        sb4.append(StringsKt.g2(str2).toString());
                                        sb4.append('\n');
                                    } else if (this.sVU.f50898a && StringsKt.G1(str2)) {
                                        zu0 zu0Var4 = (zu0) this.gmP.f50892a;
                                        String obj3 = StringsKt.i2(this.f36972J.toString()).toString();
                                        zu0Var4.getClass();
                                        ECc eCc2 = new ECc(zu0Var4.f38781b, zu0Var4.f38780W, zu0Var4.f38782f9, zu0Var4.sVU, zu0Var4.gmP, obj3, zu0Var4.f38778J, zu0Var4.PqK, zu0Var4.f38779V);
                                        if (eCc2.b()) {
                                            this.PqK.add(eCc2);
                                        }
                                        StringBuilder sb5 = this.f36972J;
                                        Intrinsics.d(sb5, "<this>");
                                        sb5.setLength(0);
                                        this.gmP.f50892a = new zu0();
                                        this.sVU.f50898a = false;
                                    }
                                }
                            } catch (Throwable unused) {
                            }
                        }
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }
}
