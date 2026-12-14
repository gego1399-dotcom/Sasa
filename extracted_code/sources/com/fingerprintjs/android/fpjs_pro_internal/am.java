package com.fingerprintjs.android.fpjs_pro_internal;

import java.util.HashMap;

/* loaded from: classes3.dex */
public class am {

    /* renamed from: a, reason: collision with root package name */
    public static final Object f27901a;

    /* renamed from: b, reason: collision with root package name */
    public static final Object f27902b;

    /* renamed from: c, reason: collision with root package name */
    public static final HashMap f27903c;

    /* renamed from: d, reason: collision with root package name */
    public static final int f27904d;

    /* renamed from: e, reason: collision with root package name */
    public static final boolean f27905e;

    /* renamed from: f, reason: collision with root package name */
    public static final int f27906f;

    /* renamed from: g, reason: collision with root package name */
    public static final int f27907g;

    /* renamed from: h, reason: collision with root package name */
    public static final byte[] f27908h = null;

    /* renamed from: i, reason: collision with root package name */
    public static final int f27909i = 0;

    /* renamed from: j, reason: collision with root package name */
    public static int f27910j = 0;

    /* renamed from: k, reason: collision with root package name */
    public static int f27911k = 1;

    /* renamed from: l, reason: collision with root package name */
    public static final int f27912l;
    public static final int m;

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:77)
        */
    static {
        /*
            Method dump skipped, instructions count: 7422
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.am.<clinit>():void");
    }

    public static int D8871(int i10) {
        int i11 = f27911k;
        int i12 = (i11 & 41) + (i11 | 41);
        f27910j = i12 % 128;
        if (i12 % 2 != 0) {
            throw null;
        }
        Object obj = f27901a;
        f27910j = (i11 + 111) % 128;
        try {
            Object[] objArr = {Integer.valueOf(i10)};
            byte[] bArr = f27908h;
            Class<?> cls = Class.forName(a(bArr[215], bArr[1130], (short) 755), true, (ClassLoader) f27902b);
            byte b7 = bArr[168];
            int i13 = f27909i;
            return ((Integer) cls.getMethod(a(bArr[77], b7, (short) ((i13 & 1328) | (i13 ^ 1328))), Integer.TYPE).invoke(obj, objArr)).intValue();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:10:0x0023 -> B:4:0x002b). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String a(byte r6, int r7, short r8) {
        /*
            int r0 = 70 - r7
            int r8 = r8 + 4
            int r6 = r6 + 33
            byte[] r0 = new byte[r0]
            int r7 = 69 - r7
            byte[] r1 = com.fingerprintjs.android.fpjs_pro_internal.am.f27908h
            r2 = 0
            if (r1 != 0) goto L15
            r3 = r1
            r4 = r2
            r1 = r0
            r0 = r8
            r8 = r7
            goto L2b
        L15:
            r3 = r2
        L16:
            byte r4 = (byte) r6
            r0[r3] = r4
            int r4 = r3 + 1
            if (r3 != r7) goto L23
            java.lang.String r6 = new java.lang.String
            r6.<init>(r0, r2)
            return r6
        L23:
            r3 = r1[r8]
            r5 = r8
            r8 = r7
            r7 = r3
            r3 = r1
            r1 = r0
            r0 = r5
        L2b:
            int r7 = -r7
            int r6 = r6 + r7
            int r6 = r6 + (-3)
            int r7 = r0 + 1
            r0 = r8
            r8 = r7
            r7 = r0
            r0 = r1
            r1 = r3
            r3 = r4
            goto L16
        */
        throw new UnsupportedOperationException("Method not decompiled: com.fingerprintjs.android.fpjs_pro_internal.am.a(byte, int, short):java.lang.String");
    }

    public static Object b(char c2, int i10, int i11) {
        Object obj = f27901a;
        int i12 = f27911k + 23;
        int i13 = i12 % 128;
        f27910j = i13;
        if (i12 % 2 != 0) {
            int i14 = 7 / 0;
        }
        f27911k = (i13 + 39) % 128;
        try {
            Object[] objArr = {Character.valueOf(c2), Integer.valueOf(i10), Integer.valueOf(i11)};
            byte[] bArr = f27908h;
            Class<?> cls = Class.forName(a(bArr[215], bArr[1130], (short) 755), true, (ClassLoader) f27902b);
            String a2 = a(bArr[77], bArr[168], (short) (f27909i | 1328));
            Class cls2 = Character.TYPE;
            Class cls3 = Integer.TYPE;
            Object invoke = cls.getMethod(a2, cls2, cls3, cls3).invoke(obj, objArr);
            int i15 = f27911k;
            int i16 = ((i15 | 59) << 1) - (i15 ^ 59);
            f27910j = i16 % 128;
            if (i16 % 2 != 0) {
                int i17 = 44 / 0;
            }
            return invoke;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static Object c(char c2, int i10, int i11, int i12, String str, Class[] clsArr) {
        Object method;
        int i13;
        int i14;
        int i15 = f27910j;
        f27911k = (((i15 | 83) << 1) - (i15 ^ 83)) % 128;
        Integer valueOf = Integer.valueOf(i12);
        HashMap hashMap = f27903c;
        Object obj = hashMap.get(valueOf);
        if (obj != null) {
            return obj;
        }
        Integer valueOf2 = Integer.valueOf(i12);
        Object obj2 = f27901a;
        int i16 = f27910j;
        f27911k = ((i16 ^ 3) + ((i16 & 3) << 1)) % 128;
        try {
            Object[] objArr = {Character.valueOf(c2), Integer.valueOf(i10), Integer.valueOf(i11)};
            byte[] bArr = f27908h;
            Class<?> cls = Class.forName(a(bArr[215], bArr[1130], (short) 755), true, (ClassLoader) f27902b);
            String a2 = a(bArr[77], bArr[168], (short) (f27909i ^ 1328));
            Class cls2 = Character.TYPE;
            Class cls3 = Integer.TYPE;
            Class cls4 = (Class) cls.getMethod(a2, cls2, cls3, cls3).invoke(obj2, objArr);
            if (str == null) {
                method = cls4.getConstructor(clsArr);
                int i17 = f27910j;
                i13 = (i17 | 87) << 1;
                i14 = i17 ^ 87;
            } else {
                method = cls4.getMethod(str, clsArr);
                int i18 = f27910j;
                i13 = (i18 | 45) << 1;
                i14 = i18 ^ 45;
            }
            f27911k = (i13 - i14) % 128;
            hashMap.put(valueOf2, method);
            return method;
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static int component9(Object obj) {
        Object obj2 = f27901a;
        int i10 = f27911k;
        int i11 = i10 + 9;
        f27910j = i11 % 128;
        if (i11 % 2 != 0) {
            int i12 = 99 / 0;
        }
        f27910j = (((i10 | 63) << 1) - (i10 ^ 63)) % 128;
        try {
            byte[] bArr = f27908h;
            Class<?> cls = Class.forName(a(bArr[215], bArr[1130], (short) 755), true, (ClassLoader) f27902b);
            byte b7 = bArr[168];
            int i13 = f27909i;
            return ((Integer) cls.getMethod(a(bArr[77], b7, (short) ((i13 & 1328) | (i13 ^ 1328))), Object.class).invoke(obj2, obj)).intValue();
        } catch (Throwable th2) {
            Throwable cause = th2.getCause();
            if (cause != null) {
                throw cause;
            }
            throw th2;
        }
    }

    public static void d() {
        int i10 = f27910j + 99;
        f27911k = i10 % 128;
        if (i10 % 2 == 0) {
            byte[] bArr = new byte[1341];
            System.arraycopy("-\u0000H\u008dð\u0007ï\u0000\u0003\u00023Èñþ÷\fô÷C»\u0000<êÎý\u0001\u0000\u0003ÿê\b÷þ\"Ø\u0005ô\u0001÷\u0000\fû\u001eØô\u0006è\u00120Â÷>åÚú\u0004\u0000\u0001\u0000ò\u001eá÷\u0000\fû\u001eØôüê\fóüþÿî#êñ\u0005Êî\u0002\u0006ì5Ñúú\u0004(ÿî0Üì\u0001\u0000ôþ\f\u0012ìê\t\u0006è\u00120½\u0006îCÖ\u0000\u0003ð\u0007ï\u0000\u0003\u00023¶þ\bú;×Ø\u0006\bþ\u000bòòô\rñÿú\u0001\u0004ê!â&×ú\u000bêñÿ;Æúø\u0004ÿðÿû\u0006ø÷\u0007ôAËð\u0007ï\u0000\u0003\u00022Æó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò:Ëô\u0014ýñÿ<Åúø\u0004ÿðÿû\u0006ø÷\u0007ôBÊð\u0007ï\u0000\u0003\u00023Åó\u0003ô\u0011ìû\u0000ð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001úë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þÿî+Úú\u0004ï,Øôÿî.Ñ\bü\u001fßûø\u0000\u001eØôÿî.ßûø\u0000\u001eØôÈ\u0000ê\u0010/È\u0000ê\u0010/\u0006è\u00120Â÷>·\u0004ú\tøô\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõÿî!Û\u0000ü\bðûøñ\bü\u0003ùÿûø\u0000ð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\föé\u0013ø÷ÿð\u0014â\u0006ò\f\u0012÷\u0013õ\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñôúù\u000b\u0012ú\u0010õËëý\u000bîþAÉñÿ;Æúø\u0004ÿðÿû\u0006ø÷\u0007ôAËð\u0007ï\u0000\u0003\u00022Æó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò:ûÊ0ú\u0000É\u0001úýû.ýÏþ,Ïû3ÿî\u001fêï\u0001÷\u0000\fûÿî0Îý\u0001\u0000\u0003ÿê\b÷þ\"Ø\u0005ôÿî!ìê\t\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñ\n\u0001ú\u001bÎ\u0006ýð\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ññÿ<Åúø\u0004ÿðÿû\u0006ø÷\u0007ôBÊð\u0007ï\u0000\u0003\u00023Åó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò;Èññÿ<Åúø\u0004ÿðÿû\u0006ø÷\u0007ôBÊð\u0007ï\u0000\u0003\u00023Åó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò;Êô\u0014ýñÿúþþ\u0006ô÷<\u0005ÿö\n\u0001ú\u000bî\u001fê\u0001ú\u0012Þÿð\u0012ù\u0011õ\u0002\u0006ò\fÿî+ÿ\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú÷\b\b\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ú\u000bú\u001dÜêüö\u0004î\fÿî.Ô\bëý$Ú\u000búüð\u0006è\u00120¶þ\bú;±\u000eö?Ñîö$Øûøþ\u001eÜÿ\n\u0001ñÿî#æê\u0001,Ô÷ÿö\u0006è\u00120¶þ\bú;±\u000eö?Ñîö(Ô÷ÿöÿî\u001eçì\u0012\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþðòýú\tÿê\f\u001eØô\nÿìøþ\u0006è\u00120Â÷>èÔúù\u000b\u0001üó\u0004\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüðþù\u0007ò\b÷þ\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüð\fê\t\u0019àóü\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þÿî.Ñÿúþþ\u0006ô÷\u001dØ\u0006\b\u0012õ\u0015õú\u000bú\u001eÔ\bëýñÿ;Æúø\u0004ÿðÿû\u0006ø÷\u0007ôAËð\u0007ï\u0000\u0003\u00022Æó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò:ËñF´Ëëý\u000bîþAÉñÿ;Æúø\u0004ÿðÿû\u0006ø÷\u0007ôAËð\u0007ï\u0000\u0003\u00022Æó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò:õÎ3üÊüþûþþÿú\u0001ûüþü4\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïH\týþ\u0003".getBytes("ISO-8859-1"), 0, bArr, 0, 1341);
            f27908h = bArr;
        } else {
            byte[] bArr2 = new byte[1341];
            System.arraycopy("-\u0000H\u008dð\u0007ï\u0000\u0003\u00023Èñþ÷\fô÷C»\u0000<êÎý\u0001\u0000\u0003ÿê\b÷þ\"Ø\u0005ô\u0001÷\u0000\fû\u001eØô\u0006è\u00120Â÷>åÚú\u0004\u0000\u0001\u0000ò\u001eá÷\u0000\fû\u001eØôüê\fóüþÿî#êñ\u0005Êî\u0002\u0006ì5Ñúú\u0004(ÿî0Üì\u0001\u0000ôþ\f\u0012ìê\t\u0006è\u00120½\u0006îCÖ\u0000\u0003ð\u0007ï\u0000\u0003\u00023¶þ\bú;×Ø\u0006\bþ\u000bòòô\rñÿú\u0001\u0004ê!â&×ú\u000bêñÿ;Æúø\u0004ÿðÿû\u0006ø÷\u0007ôAËð\u0007ï\u0000\u0003\u00022Æó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò:Ëô\u0014ýñÿ<Åúø\u0004ÿðÿû\u0006ø÷\u0007ôBÊð\u0007ï\u0000\u0003\u00023Åó\u0003ô\u0011ìû\u0000ð\u0007ï\u0000\u0003\u00023Êîý?êÛì\bð\nòø\"éó\n\u0001úë\u0000ý\nô÷0Îý\u0001\u0000\u0003ÿê\b÷þð\u0007ï\u0000\u0003\u00023Êîý?êÎý&Øú\nþòöÿî(Ø\u0002ò\b\u0005ò(Îý\u0001\u0000\u0003ÿê\b÷þÿî+Úú\u0004ï,Øôÿî.Ñ\bü\u001fßûø\u0000\u001eØôÿî.ßûø\u0000\u001eØôÈ\u0000ê\u0010/È\u0000ê\u0010/\u0006è\u00120Â÷>·\u0004ú\tøô\u0006è\u00120¿\bð\u00046Ø×\u0003ü\fõÿî!Û\u0000ü\bðûøñ\bü\u0003ùÿûø\u0000ð\u0007ï\u0000\u0003\u00023¼ùBéÊ\tú\u0005=Ë\u000eðü\u0007÷þ\föé\u0013ø÷ÿð\u0014â\u0006ò\f\u0012÷\u0013õ\u0006è\u00120Â÷>â÷\u0007Ê\u0012ûòù\b÷þë\u0000ý\nô÷\u001dèù\u0005\u0015áúý\u0000ó\u0006è\u00120Â÷>åÚú\u0004\u0013×þ\u0001øþ\u001eÜÿ\n\u0001ñôúù\u000b\u0012ú\u0010õËëý\u000bîþAÉñÿ;Æúø\u0004ÿðÿû\u0006ø÷\u0007ôAËð\u0007ï\u0000\u0003\u00022Æó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò:ûÊ0ú\u0000É\u0001úýû.ýÏþ,Ïû3ÿî\u001fêï\u0001÷\u0000\fûÿî0Îý\u0001\u0000\u0003ÿê\b÷þ\"Ø\u0005ôÿî!ìê\t\u0006è\u00120Â÷>éÊ\fýþð\nþ\u0018Øûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>âØûøþ\u001eÜÿ\n\u0001ñ\u0006è\u00120Â÷>çàê\u0010\u0015Øûøþ\u001eÜÿ\n\u0001ñ\n\u0001ú\u001bÎ\u0006ýð\u0006è\u00120Â÷>éÆ\u0002\f!Ìý\u000eå-Øûøþ\u001eÜÿ\n\u0001ññÿ<Åúø\u0004ÿðÿû\u0006ø÷\u0007ôBÊð\u0007ï\u0000\u0003\u00023Åó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò;Èññÿ<Åúø\u0004ÿðÿû\u0006ø÷\u0007ôBÊð\u0007ï\u0000\u0003\u00023Åó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò;Êô\u0014ýñÿúþþ\u0006ô÷<\u0005ÿö\n\u0001ú\u000bî\u001fê\u0001ú\u0012Þÿð\u0012ù\u0011õ\u0002\u0006ò\fÿî+ÿ\u0006è\u00120Â÷>åÚú\u0004\u001eÜï\rî\u0006öù\u0002ú÷\b\b\u0000òó\nû:¸÷\u0003ü\fõ<çÜê/Úú\u0004ú\u000bú\u001dÜêüö\u0004î\fÿî.Ô\bëý$Ú\u000búüð\u0006è\u00120¶þ\bú;±\u000eö?Ñîö$Øûøþ\u001eÜÿ\n\u0001ñÿî#æê\u0001,Ô÷ÿö\u0006è\u00120¶þ\bú;±\u000eö?Ñîö(Ô÷ÿöÿî\u001eçì\u0012\u0006è\u00120½\u0002÷>éÆ\u0002\f Ê\fýþðòýú\tÿê\f\u001eØô\nÿìøþ\u0006è\u00120Â÷>èÔúù\u000b\u0001üó\u0004\u0000òó\nû:¸÷\u0003ü\fõ<âØ\u001eåõûúö2Üê2Ô\bëý$Ú\u000búüð\u0006è\u00120¿\bð\u00046èÔ\bëý$Ú\u000búüðþù\u0007ò\b÷þ\u0000òó\nû:¸÷\u0003ü\fõ<éÞë\u000b\u001eÜê2Ô\bëý$Ú\u000búüð\fê\t\u0019àóü\nê\bð\u000e\u0016à\u0004í\u000eìö2Øô\nÿì\u0002ú\u0006\u0001ï\nê\bð\u000e\u0016à\u0004í\u000eìö&ìê\t Ö\u0004õ\u0005ô÷þÿî.Ñÿúþþ\u0006ô÷\u001dØ\u0006\b\u0012õ\u0015õú\u000bú\u001eÔ\bëýñÿ;Æúø\u0004ÿðÿû\u0006ø÷\u0007ôAËð\u0007ï\u0000\u0003\u00022Æó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò:ËñF´Ëëý\u000bîþAÉñÿ;Æúø\u0004ÿðÿû\u0006ø÷\u0007ôAËð\u0007ï\u0000\u0003\u00022Æó\u0003ô\u0011ìû\u0000\róø÷\fð\u0001\nò:õÎ3üÊüþûþþÿú\u0001ûüþü4\u0012ö\u0014õ·üL·\u0002òý\u0007þûõõP±\u0004üïH\týþ\u0003".getBytes("ISO-8859-1"), 0, bArr2, 0, 1341);
            f27908h = bArr2;
        }
        f27909i = 5;
        int i11 = f27911k + 31;
        f27910j = i11 % 128;
        if (i11 % 2 != 0) {
            throw null;
        }
    }

    public static Object e(int i10) {
        int i11 = f27911k + 3;
        f27910j = i11 % 128;
        int i12 = i11 % 2;
        int i13 = f27904d;
        HashMap hashMap = f27903c;
        Integer valueOf = Integer.valueOf(i10 ^ i13);
        if (i12 != 0) {
            hashMap.get(valueOf);
            throw null;
        }
        Object obj = hashMap.get(valueOf);
        int i14 = f27911k;
        f27910j = ((i14 ^ 31) + ((i14 & 31) << 1)) % 128;
        return obj;
    }
}
