package io.sentry.android.core.internal.tombstone;

import Ak.C0111h;
import com.huawei.hms.adapter.internal.AvailableCode;
import com.oppwa.mobile.connect.BuildConfig;
import g0.AbstractC3328c;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.protocol.DebugImage;
import io.sentry.protocol.DebugMeta;
import io.sentry.protocol.Message;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.k;
import io.sentry.protocol.r;
import io.sentry.protocol.s;
import io.sentry.protocol.t;
import io.sentry.protocol.u;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Objects;
import nf.C4430a;
import org.chromium.net.impl.JavaUploadDataSinkBase;
import p5.d;
import pj.AbstractC4600a;

/* loaded from: classes4.dex */
public final class c implements Closeable {

    /* renamed from: a, reason: collision with root package name */
    public final InputStream f48479a;

    /* renamed from: b, reason: collision with root package name */
    public final List f48480b;

    /* renamed from: c, reason: collision with root package name */
    public final List f48481c;

    /* renamed from: d, reason: collision with root package name */
    public final String f48482d;

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f48483e;

    public c(InputStream inputStream, List list, List list2, String str) {
        HashMap hashMap = new HashMap();
        this.f48483e = hashMap;
        this.f48479a = inputStream;
        this.f48480b = list;
        this.f48481c = list2;
        this.f48482d = str;
        hashMap.put("SIGILL", "IllegalInstruction");
        hashMap.put("SIGTRAP", "Trap");
        hashMap.put("SIGABRT", "Abort");
        hashMap.put("SIGBUS", "BusError");
        hashMap.put("SIGFPE", "FloatingPointException");
        hashMap.put("SIGSEGV", "Segfault");
    }

    public final SentryEvent a() {
        c cVar;
        DebugImage a2;
        Map map;
        int i10;
        DebugImage a10;
        Y6.b bVar;
        ArrayList arrayList;
        Y6.b bVar2;
        Y6.b bVar3;
        ArrayList arrayList2;
        Y6.b bVar4;
        ArrayList arrayList3;
        ArrayList arrayList4;
        Y6.b bVar5;
        Y6.b bVar6;
        Y6.b bVar7;
        InputStream inputStream = this.f48479a;
        if (inputStream == null) {
            throw new IOException("No InputStream provided; use parse(Tombstone) instead.");
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[JavaUploadDataSinkBase.DEFAULT_UPLOAD_BUFFER_SIZE];
        while (true) {
            int read = inputStream.read(bArr);
            if (read == -1) {
                break;
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
        Y6.b bVar8 = new Y6.b(byteArrayOutputStream.toByteArray());
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayList arrayList7 = new ArrayList();
        HashMap hashMap = new HashMap();
        HashMap hashMap2 = new HashMap();
        ArrayList arrayList8 = new ArrayList();
        ArrayList arrayList9 = new ArrayList();
        ArrayList arrayList10 = new ArrayList();
        String str = "";
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        String str2 = "";
        C0111h c0111h = null;
        while (true) {
            int f6 = bVar8.f();
            if (f6 == 0) {
                String str3 = str;
                int i14 = i13;
                List unmodifiableList = Collections.unmodifiableList(arrayList5);
                Collections.unmodifiableList(arrayList6);
                Collections.unmodifiableList(arrayList7);
                Map unmodifiableMap = Collections.unmodifiableMap(hashMap);
                Collections.unmodifiableMap(hashMap2);
                List unmodifiableList2 = Collections.unmodifiableList(arrayList8);
                Collections.unmodifiableList(arrayList9);
                Collections.unmodifiableList(arrayList10);
                SentryEvent sentryEvent = new SentryEvent();
                sentryEvent.setLevel(SentryLevel.FATAL);
                sentryEvent.setPlatform("native");
                Message message = new Message();
                String join = String.join(" ", unmodifiableList);
                if (c0111h != null) {
                    Locale locale = Locale.ROOT;
                    String concat = !str2.isEmpty() ? str2.concat(": ") : str3;
                    message.f49255a = concat + "Fatal signal " + ((String) c0111h.f922d) + " (" + c0111h.f920b + "), " + ((String) c0111h.f923e) + " (" + c0111h.f921c + "), pid = " + i12 + " (" + join + ")";
                } else {
                    Locale locale2 = Locale.ROOT;
                    message.f49255a = "Fatal exit pid = " + i12 + " (" + join + ")";
                }
                sentryEvent.setMessage(message);
                ArrayList arrayList11 = new ArrayList();
                Iterator it = unmodifiableList2.iterator();
                b bVar9 = null;
                while (it.hasNext()) {
                    p5.b bVar10 = (p5.b) it.next();
                    boolean z5 = bVar10.f53842d;
                    long j10 = bVar10.f53840b;
                    long j11 = bVar10.f53839a;
                    Map map2 = unmodifiableMap;
                    Iterator it2 = it;
                    long j12 = bVar10.f53841c;
                    String str4 = bVar10.f53844f;
                    String str5 = bVar10.f53843e;
                    if (z5 && !str5.isEmpty()) {
                        map = map2;
                        if (!str5.startsWith("/dev/")) {
                            if (str4.isEmpty()) {
                                if (bVar9 != null) {
                                    long j13 = i11;
                                    i10 = i12;
                                    if (bVar9.f48472a.equals(str5)) {
                                        long j14 = bVar9.f48477f;
                                        if (j11 >= j14) {
                                            long j15 = bVar9.f48478g;
                                            if (j12 >= j15) {
                                                long j16 = (j11 - j14) - (j12 - (j15 + (j14 - bVar9.f48476e)));
                                                if (j13 <= 0) {
                                                    j13 = 4096;
                                                }
                                                long max = Math.max(j13, 16384L);
                                                if (j16 >= (-max) && j16 <= max) {
                                                    bVar9.f48475d = Math.max(bVar9.f48475d, j10);
                                                    bVar9.f48476e = j11;
                                                    bVar9.f48477f = j10;
                                                    bVar9.f48478g = j12;
                                                }
                                            }
                                        }
                                    }
                                    it = it2;
                                    unmodifiableMap = map;
                                    i12 = i10;
                                }
                            } else if (bVar9 != null && bVar9.f48472a.equals(str5) && bVar9.f48473b.equals(str4)) {
                                bVar9.f48475d = Math.max(bVar9.f48475d, j10);
                                bVar9.f48476e = j11;
                                bVar9.f48477f = j10;
                                bVar9.f48478g = j12;
                            } else {
                                if (bVar9 != null && (a10 = bVar9.a()) != null) {
                                    arrayList11.add(a10);
                                }
                                bVar9 = new b();
                                bVar9.f48472a = str5;
                                bVar9.f48473b = str4;
                                bVar9.f48474c = j11;
                                bVar9.f48475d = j10;
                                bVar9.f48476e = j11;
                                bVar9.f48477f = j10;
                                bVar9.f48478g = j12;
                            }
                        }
                    } else {
                        map = map2;
                    }
                    i10 = i12;
                    it = it2;
                    unmodifiableMap = map;
                    i12 = i10;
                }
                Map map3 = unmodifiableMap;
                int i15 = i12;
                if (bVar9 != null && (a2 = bVar9.a()) != null) {
                    arrayList11.add(a2);
                }
                DebugMeta debugMeta = new DebugMeta();
                debugMeta.b(arrayList11);
                sentryEvent.setDebugMeta(debugMeta);
                SentryException sentryException = new SentryException();
                if (c0111h != null) {
                    String str6 = (String) c0111h.f922d;
                    sentryException.f49271a = str6;
                    cVar = this;
                    sentryException.f49272b = (String) cVar.f48483e.get(str6);
                    k kVar = new k();
                    kVar.f49361a = a.TOMBSTONE.getValue();
                    kVar.f49364d = Boolean.FALSE;
                    kVar.f49367g = Boolean.TRUE;
                    HashMap hashMap3 = new HashMap();
                    hashMap3.put("number", Integer.valueOf(c0111h.f920b));
                    hashMap3.put("name", (String) c0111h.f922d);
                    hashMap3.put("code", Integer.valueOf(c0111h.f921c));
                    hashMap3.put("code_name", (String) c0111h.f923e);
                    kVar.f49365e = new HashMap(hashMap3);
                    sentryException.f49276f = kVar;
                } else {
                    cVar = this;
                }
                sentryException.f49274d = Long.valueOf(i14);
                ArrayList arrayList12 = new ArrayList(1);
                arrayList12.add(sentryException);
                sentryEvent.setExceptions(arrayList12);
                List<SentryException> exceptions = sentryEvent.getExceptions();
                Objects.requireNonNull(exceptions);
                SentryException sentryException2 = exceptions.get(0);
                ArrayList arrayList13 = new ArrayList();
                Iterator it3 = map3.entrySet().iterator();
                while (it3.hasNext()) {
                    d dVar = (d) ((Map.Entry) it3.next()).getValue();
                    u uVar = new u();
                    uVar.f49442a = Long.valueOf(((Integer) r5.getKey()).intValue());
                    uVar.f49444c = dVar.f53848b;
                    ArrayList arrayList14 = new ArrayList();
                    Iterator it4 = dVar.f53850d.iterator();
                    while (it4.hasNext()) {
                        p5.a aVar = (p5.a) it4.next();
                        String str7 = aVar.f53837d;
                        long j17 = aVar.f53835b;
                        String str8 = aVar.f53836c;
                        Iterator it5 = it3;
                        if (str7.endsWith("libart.so") || (str7.startsWith("<anonymous") && str8.isEmpty())) {
                            it3 = it5;
                        } else {
                            r rVar = new r();
                            rVar.f49429l = str7;
                            rVar.f49422e = str8;
                            Iterator it6 = it4;
                            rVar.f49432q = String.format("0x%x", Long.valueOf(j17));
                            if (!aVar.f53838e.isEmpty()) {
                                long j18 = aVar.f53834a;
                                if (j17 >= j18) {
                                    rVar.f49430o = String.format("0x%x", Long.valueOf(j17 - j18));
                                }
                            }
                            Boolean q5 = str8.isEmpty() ? Boolean.FALSE : Zg.a.q(str8, cVar.f48480b, cVar.f48481c);
                            String str9 = cVar.f48482d;
                            rVar.f49428k = Boolean.valueOf((q5 != null && q5.booleanValue()) || (str9 != null && str7.startsWith(str9)));
                            arrayList14.add(0, rVar);
                            it3 = it5;
                            it4 = it6;
                        }
                    }
                    Iterator it7 = it3;
                    t tVar = new t();
                    tVar.f49437a = arrayList14;
                    tVar.f49440d = s.NONE;
                    HashMap hashMap4 = new HashMap();
                    for (p5.c cVar2 : dVar.f53849c) {
                        hashMap4.put(cVar2.f53845a, String.format("0x%x", Long.valueOf(cVar2.f53846b)));
                    }
                    tVar.f49438b = hashMap4;
                    uVar.f49450i = tVar;
                    int i16 = dVar.f53847a;
                    if (i14 == i16) {
                        uVar.f49446e = Boolean.TRUE;
                        sentryException2.f49275e = tVar;
                    }
                    int i17 = i15;
                    if (i17 == i16) {
                        uVar.f49444c = "main";
                        uVar.f49449h = Boolean.TRUE;
                    }
                    arrayList13.add(uVar);
                    i15 = i17;
                    it3 = it7;
                }
                sentryEvent.setThreads(arrayList13);
                return sentryEvent;
            }
            int i18 = f6 >>> 3;
            String str10 = str;
            int i19 = f6 & 7;
            int i20 = i13;
            switch (i18) {
                case 1:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 0, i19);
                    int g8 = (int) bVar.g();
                    int[] e10 = AbstractC3328c.e(6);
                    int length = e10.length;
                    for (int i21 = 0; i21 < length && AbstractC3328c.d(e10[i21]) != g8; i21++) {
                    }
                    i13 = i20;
                    break;
                case 2:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 2, i19);
                    bVar.e();
                    i13 = i20;
                    break;
                case 3:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 2, i19);
                    bVar.e();
                    i13 = i20;
                    break;
                case 4:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 2, i19);
                    bVar.e();
                    i13 = i20;
                    break;
                case 5:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 0, i19);
                    i12 = (int) bVar.g();
                    i13 = i20;
                    break;
                case 6:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 0, i19);
                    i13 = (int) bVar.g();
                    break;
                case 7:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 0, i19);
                    bVar.g();
                    i13 = i20;
                    break;
                case 8:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 2, i19);
                    bVar.e();
                    i13 = i20;
                    break;
                case 9:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 2, i19);
                    arrayList5.add(bVar.e());
                    i13 = i20;
                    break;
                case 10:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 2, i19);
                    Y6.b d7 = bVar.d();
                    String str11 = str10;
                    String str12 = str11;
                    int i22 = 0;
                    int i23 = 0;
                    while (true) {
                        int f10 = d7.f();
                        if (f10 == 0) {
                            c0111h = new C0111h(i22, str11, i23, str12);
                            i13 = i20;
                            break;
                        } else {
                            int i24 = f10 >>> 3;
                            int i25 = f10 & 7;
                            switch (i24) {
                                case 1:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 0, i25);
                                    i22 = (int) bVar2.g();
                                    break;
                                case 2:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 2, i25);
                                    str11 = bVar2.e();
                                    break;
                                case 3:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 0, i25);
                                    i23 = (int) bVar2.g();
                                    break;
                                case 4:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 2, i25);
                                    str12 = bVar2.e();
                                    break;
                                case 5:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 0, i25);
                                    bVar2.b();
                                    break;
                                case 6:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 0, i25);
                                    bVar2.g();
                                    break;
                                case 7:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 0, i25);
                                    bVar2.g();
                                    break;
                                case 8:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 0, i25);
                                    bVar2.b();
                                    break;
                                case 9:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 0, i25);
                                    bVar2.g();
                                    break;
                                case 10:
                                    bVar2 = d7;
                                    Y6.b.a(i24, 2, i25);
                                    AbstractC4600a.d(bVar2.d());
                                    break;
                                default:
                                    d7.h(i25);
                                    bVar2 = d7;
                                    break;
                            }
                            d7 = bVar2;
                        }
                    }
                case 11:
                case 12:
                case 13:
                default:
                    bVar8.h(i19);
                    bVar = bVar8;
                    arrayList = arrayList6;
                    i13 = i20;
                    break;
                case 14:
                    bVar = bVar8;
                    arrayList = arrayList6;
                    Y6.b.a(i18, 2, i19);
                    str2 = bVar.e();
                    i13 = i20;
                    break;
                case 15:
                    bVar = bVar8;
                    int i26 = 2;
                    Y6.b.a(i18, 2, i19);
                    Y6.b d8 = bVar.d();
                    while (true) {
                        int f11 = d8.f();
                        if (f11 == 0) {
                            arrayList = arrayList6;
                            arrayList7.add(new C4430a(7));
                            i13 = i20;
                            break;
                        } else {
                            int i27 = f11 >>> 3;
                            int i28 = f11 & 7;
                            if (i27 != 1) {
                                if (i27 != i26) {
                                    d8.h(i28);
                                } else {
                                    Y6.b.a(i27, i26, i28);
                                    Y6.b d10 = d8.d();
                                    while (true) {
                                        int f12 = d10.f();
                                        if (f12 != 0) {
                                            int i29 = f12 >>> 3;
                                            int i30 = f12 & 7;
                                            Y6.b bVar11 = d8;
                                            if (i29 == 1) {
                                                bVar4 = d10;
                                                arrayList3 = arrayList6;
                                                Y6.b.a(i29, 0, i30);
                                                int g9 = (int) bVar4.g();
                                                int[] e11 = AbstractC3328c.e(2);
                                                int length2 = e11.length;
                                                for (int i31 = 0; i31 < length2 && AbstractC3328c.d(e11[i31]) != g9; i31++) {
                                                }
                                            } else if (i29 == i26) {
                                                bVar4 = d10;
                                                arrayList3 = arrayList6;
                                                Y6.b.a(i29, 0, i30);
                                                int g10 = (int) bVar4.g();
                                                int[] e12 = AbstractC3328c.e(6);
                                                int length3 = e12.length;
                                                for (int i32 = 0; i32 < length3 && AbstractC3328c.d(e12[i32]) != g10; i32++) {
                                                }
                                            } else if (i29 != 3) {
                                                d10.h(i30);
                                                bVar4 = d10;
                                                arrayList3 = arrayList6;
                                            } else {
                                                Y6.b.a(i29, i26, i30);
                                                Y6.b d11 = d10.d();
                                                ArrayList arrayList15 = new ArrayList();
                                                ArrayList arrayList16 = new ArrayList();
                                                while (true) {
                                                    int f13 = d11.f();
                                                    if (f13 != 0) {
                                                        int i33 = f13 >>> 3;
                                                        Y6.b bVar12 = d10;
                                                        int i34 = f13 & 7;
                                                        switch (i33) {
                                                            case 1:
                                                                arrayList4 = arrayList6;
                                                                Y6.b.a(i33, 0, i34);
                                                                d11.g();
                                                                break;
                                                            case 2:
                                                                arrayList4 = arrayList6;
                                                                Y6.b.a(i33, 0, i34);
                                                                d11.g();
                                                                break;
                                                            case 3:
                                                                arrayList4 = arrayList6;
                                                                Y6.b.a(i33, 0, i34);
                                                                d11.g();
                                                                break;
                                                            case 4:
                                                                arrayList4 = arrayList6;
                                                                Y6.b.a(i33, 2, i34);
                                                                arrayList15.add(AbstractC4600a.c(d11.d()));
                                                                break;
                                                            case 5:
                                                                arrayList4 = arrayList6;
                                                                Y6.b.a(i33, 0, i34);
                                                                d11.g();
                                                                break;
                                                            case 6:
                                                                arrayList4 = arrayList6;
                                                                Y6.b.a(i33, 2, i34);
                                                                arrayList16.add(AbstractC4600a.c(d11.d()));
                                                                break;
                                                            default:
                                                                d11.h(i34);
                                                                arrayList4 = arrayList6;
                                                                break;
                                                        }
                                                        d10 = bVar12;
                                                        arrayList6 = arrayList4;
                                                    } else {
                                                        bVar4 = d10;
                                                        arrayList3 = arrayList6;
                                                        Collections.unmodifiableList(arrayList15);
                                                        Collections.unmodifiableList(arrayList16);
                                                    }
                                                }
                                            }
                                            d8 = bVar11;
                                            d10 = bVar4;
                                            arrayList6 = arrayList3;
                                            i26 = 2;
                                        }
                                    }
                                }
                                bVar3 = d8;
                                arrayList2 = arrayList6;
                            } else {
                                bVar3 = d8;
                                arrayList2 = arrayList6;
                                Y6.b.a(i27, i26, i28);
                                bVar3.e();
                            }
                            d8 = bVar3;
                            arrayList6 = arrayList2;
                        }
                    }
                case 16:
                    bVar = bVar8;
                    Y6.b.a(i18, 2, i19);
                    AbstractC4600a.e(bVar.d(), hashMap);
                    arrayList = arrayList6;
                    i13 = i20;
                    break;
                case 17:
                    bVar = bVar8;
                    Y6.b.a(i18, 2, i19);
                    Y6.b d12 = bVar.d();
                    long j19 = 0;
                    long j20 = 0;
                    long j21 = 0;
                    String str13 = str10;
                    String str14 = str13;
                    boolean z6 = false;
                    while (true) {
                        int f14 = d12.f();
                        if (f14 != 0) {
                            int i35 = f14 >>> 3;
                            int i36 = f14 & 7;
                            switch (i35) {
                                case 1:
                                    Y6.b.a(i35, 0, i36);
                                    j19 = d12.g();
                                    break;
                                case 2:
                                    Y6.b.a(i35, 0, i36);
                                    j20 = d12.g();
                                    break;
                                case 3:
                                    Y6.b.a(i35, 0, i36);
                                    j21 = d12.g();
                                    break;
                                case 4:
                                    Y6.b.a(i35, 0, i36);
                                    z6 = d12.b();
                                    break;
                                case 5:
                                    Y6.b.a(i35, 0, i36);
                                    d12.b();
                                    break;
                                case 6:
                                    Y6.b.a(i35, 0, i36);
                                    d12.b();
                                    break;
                                case 7:
                                    Y6.b.a(i35, 2, i36);
                                    str13 = d12.e();
                                    break;
                                case 8:
                                    Y6.b.a(i35, 2, i36);
                                    str14 = d12.e();
                                    break;
                                case 9:
                                    Y6.b.a(i35, 0, i36);
                                    d12.g();
                                    break;
                                default:
                                    d12.h(i36);
                                    break;
                            }
                        } else {
                            arrayList8.add(new p5.b(j19, j20, j21, str13, str14, z6));
                            arrayList = arrayList6;
                            i13 = i20;
                            break;
                        }
                    }
                case 18:
                    bVar = bVar8;
                    Y6.b.a(i18, 2, i19);
                    Y6.b d13 = bVar.d();
                    ArrayList arrayList17 = new ArrayList();
                    while (true) {
                        int f15 = d13.f();
                        if (f15 == 0) {
                            C4430a c4430a = new C4430a(10);
                            Collections.unmodifiableList(arrayList17);
                            arrayList9.add(c4430a);
                            arrayList = arrayList6;
                            i13 = i20;
                            break;
                        } else {
                            int i37 = f15 >>> 3;
                            int i38 = f15 & 7;
                            if (i37 == 1) {
                                bVar5 = d13;
                                Y6.b.a(i37, 2, i38);
                                bVar5.e();
                            } else if (i37 != 2) {
                                d13.h(i38);
                                bVar5 = d13;
                            } else {
                                Y6.b.a(i37, 2, i38);
                                Y6.b d14 = d13.d();
                                while (true) {
                                    int f16 = d14.f();
                                    if (f16 != 0) {
                                        int i39 = f16 >>> 3;
                                        int i40 = f16 & 7;
                                        switch (i39) {
                                            case 1:
                                                bVar6 = d13;
                                                Y6.b.a(i39, 2, i40);
                                                d14.e();
                                                break;
                                            case 2:
                                                bVar6 = d13;
                                                Y6.b.a(i39, 0, i40);
                                                d14.g();
                                                break;
                                            case 3:
                                                bVar6 = d13;
                                                Y6.b.a(i39, 0, i40);
                                                d14.g();
                                                break;
                                            case 4:
                                                bVar6 = d13;
                                                Y6.b.a(i39, 0, i40);
                                                d14.g();
                                                break;
                                            case 5:
                                                bVar6 = d13;
                                                Y6.b.a(i39, 2, i40);
                                                d14.e();
                                                break;
                                            case 6:
                                                bVar6 = d13;
                                                Y6.b.a(i39, 2, i40);
                                                d14.e();
                                                break;
                                            default:
                                                d14.h(i40);
                                                bVar6 = d13;
                                                break;
                                        }
                                        d13 = bVar6;
                                    } else {
                                        bVar5 = d13;
                                        arrayList17.add(new C4430a(11));
                                    }
                                }
                            }
                            d13 = bVar5;
                        }
                    }
                case 19:
                    bVar = bVar8;
                    int i41 = 2;
                    Y6.b.a(i18, 2, i19);
                    Y6.b d15 = bVar.d();
                    while (true) {
                        int f17 = d15.f();
                        if (f17 == 0) {
                            arrayList10.add(new C4430a(9));
                            arrayList = arrayList6;
                            i13 = i20;
                            break;
                        } else {
                            int i42 = f17 >>> 3;
                            int i43 = f17 & 7;
                            if (i42 == 1) {
                                Y6.b.a(i42, 0, i43);
                                d15.g();
                            } else if (i42 == i41) {
                                Y6.b.a(i42, i41, i43);
                                d15.e();
                            } else if (i42 == 3) {
                                Y6.b.a(i42, i41, i43);
                                d15.e();
                            } else if (i42 != 4) {
                                d15.h(i43);
                            } else {
                                Y6.b.a(i42, 0, i43);
                                d15.g();
                            }
                            i41 = 2;
                        }
                    }
                case 20:
                    bVar = bVar8;
                    Y6.b.a(i18, 0, i19);
                    bVar.g();
                    arrayList = arrayList6;
                    i13 = i20;
                    break;
                case 21:
                    bVar = bVar8;
                    int i44 = 2;
                    Y6.b.a(i18, 2, i19);
                    Y6.b d16 = bVar.d();
                    while (true) {
                        int f18 = d16.f();
                        if (f18 == 0) {
                            arrayList6.add(new C4430a(8));
                            arrayList = arrayList6;
                            i13 = i20;
                            break;
                        } else {
                            int i45 = f18 >>> 3;
                            int i46 = f18 & 7;
                            if (i45 == 1) {
                                Y6.b.a(i45, i44, i46);
                                d16.c();
                            } else if (i45 != i44) {
                                d16.h(i46);
                            } else {
                                Y6.b.a(i45, i44, i46);
                                d16.c();
                            }
                            i44 = 2;
                        }
                    }
                case 22:
                    bVar = bVar8;
                    Y6.b.a(i18, 0, i19);
                    i11 = (int) bVar.g();
                    arrayList = arrayList6;
                    i13 = i20;
                    break;
                case 23:
                    bVar = bVar8;
                    Y6.b.a(i18, 0, i19);
                    bVar.b();
                    arrayList = arrayList6;
                    i13 = i20;
                    break;
                case BuildConfig.MIN_SDK_VERSION /* 24 */:
                    bVar = bVar8;
                    Y6.b.a(i18, 0, i19);
                    int g11 = (int) bVar.g();
                    int[] e13 = AbstractC3328c.e(6);
                    int length4 = e13.length;
                    for (int i47 = 0; i47 < length4 && AbstractC3328c.d(e13[i47]) != g11; i47++) {
                    }
                    arrayList = arrayList6;
                    i13 = i20;
                    break;
                case AvailableCode.ERROR_ON_ACTIVITY_RESULT /* 25 */:
                    bVar = bVar8;
                    Y6.b.a(i18, 2, i19);
                    AbstractC4600a.e(bVar.d(), hashMap2);
                    arrayList = arrayList6;
                    i13 = i20;
                    break;
                case AvailableCode.ERROR_NO_ACTIVITY /* 26 */:
                    Y6.b.a(i18, 2, i19);
                    Y6.b d17 = bVar8.d();
                    ArrayList arrayList18 = new ArrayList();
                    while (true) {
                        int f19 = d17.f();
                        if (f19 == 0) {
                            bVar = bVar8;
                            Collections.unmodifiableList(arrayList18);
                            arrayList = arrayList6;
                            i13 = i20;
                            break;
                        } else {
                            Y6.b bVar13 = bVar8;
                            int i48 = f19 >>> 3;
                            int i49 = f19 & 7;
                            if (i48 == 1) {
                                bVar7 = d17;
                                Y6.b.a(i48, 0, i49);
                                bVar7.g();
                            } else if (i48 != 2) {
                                d17.h(i49);
                                bVar7 = d17;
                            } else {
                                Y6.b.a(i48, 2, i49);
                                Y6.b d18 = d17.d();
                                while (true) {
                                    int f20 = d18.f();
                                    if (f20 != 0) {
                                        int i50 = f20 >>> 3;
                                        int i51 = f20 & 7;
                                        Y6.b bVar14 = d17;
                                        if (i50 == 1) {
                                            Y6.b.a(i50, 2, i51);
                                            AbstractC4600a.c(d18.d());
                                        } else if (i50 == 2) {
                                            Y6.b.a(i50, 0, i51);
                                            d18.g();
                                        } else if (i50 != 3) {
                                            d18.h(i51);
                                        } else {
                                            Y6.b.a(i50, 0, i51);
                                            d18.g();
                                        }
                                        d17 = bVar14;
                                    } else {
                                        bVar7 = d17;
                                        arrayList18.add(new C4430a(13));
                                    }
                                }
                            }
                            d17 = bVar7;
                            bVar8 = bVar13;
                        }
                    }
            }
            str = str10;
            bVar8 = bVar;
            arrayList6 = arrayList;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        InputStream inputStream = this.f48479a;
        if (inputStream != null) {
            inputStream.close();
        }
    }
}
