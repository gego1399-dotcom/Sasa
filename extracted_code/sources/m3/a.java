package M3;

import C2.AbstractC0209b;
import C2.InterfaceC0214g;
import C2.y;
import H3.b;
import H3.l;
import H3.m;
import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import hd.J;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes3.dex */
public final class a implements m {

    /* renamed from: d, reason: collision with root package name */
    public static final Pattern f10140d = Pattern.compile("\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d{3}))?)\\s*");

    /* renamed from: e, reason: collision with root package name */
    public static final Pattern f10141e = Pattern.compile("\\{\\\\.*?\\}");

    /* renamed from: a, reason: collision with root package name */
    public final StringBuilder f10142a = new StringBuilder();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f10143b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final y f10144c = new y();

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:10:0x0070, code lost:
    
        r1 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x008c, code lost:
    
        if (r22.equals("{\\an9}") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x009c, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0093, code lost:
    
        if (r22.equals("{\\an8}") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x009a, code lost:
    
        if (r22.equals("{\\an7}") != false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b1, code lost:
    
        if (r22.equals("{\\an3}") != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00c1, code lost:
    
        r3 = 2;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00b8, code lost:
    
        if (r22.equals("{\\an2}") != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00bf, code lost:
    
        if (r22.equals("{\\an1}") != false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x0054, code lost:
    
        if (r22.equals("{\\an7}") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x007d, code lost:
    
        r1 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x005b, code lost:
    
        if (r22.equals("{\\an6}") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x0067, code lost:
    
        if (r22.equals("{\\an4}") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x006e, code lost:
    
        if (r22.equals("{\\an3}") != false) goto L25;
     */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x007b, code lost:
    
        if (r22.equals("{\\an1}") != false) goto L29;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0048, code lost:
    
        if (r22.equals("{\\an9}") != false) goto L25;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static B2.b a(android.text.Spanned r21, java.lang.String r22) {
        /*
            Method dump skipped, instructions count: 340
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: M3.a.a(android.text.Spanned, java.lang.String):B2.b");
    }

    public static long b(Matcher matcher, int i10) {
        String group = matcher.group(i10 + 1);
        long parseLong = group != null ? Long.parseLong(group) * 3600000 : 0L;
        String group2 = matcher.group(i10 + 2);
        group2.getClass();
        long parseLong2 = (Long.parseLong(group2) * 60000) + parseLong;
        String group3 = matcher.group(i10 + 3);
        group3.getClass();
        long parseLong3 = (Long.parseLong(group3) * 1000) + parseLong2;
        String group4 = matcher.group(i10 + 4);
        if (group4 != null) {
            parseLong3 += Long.parseLong(group4);
        }
        return parseLong3 * 1000;
    }

    @Override // H3.m
    public final int H() {
        return 1;
    }

    @Override // H3.m
    public final void h(byte[] bArr, int i10, int i11, l lVar, InterfaceC0214g interfaceC0214g) {
        String n;
        String str;
        a aVar = this;
        long j10 = lVar.f6151a;
        y yVar = aVar.f10144c;
        yVar.K(i10 + i11, bArr);
        yVar.M(i10);
        Charset I10 = yVar.I();
        if (I10 == null) {
            I10 = StandardCharsets.UTF_8;
        }
        long j11 = -9223372036854775807L;
        ArrayList arrayList = (j10 == -9223372036854775807L || !lVar.f6152b) ? null : new ArrayList();
        while (true) {
            String n3 = yVar.n(I10);
            if (n3 == null) {
                break;
            }
            if (!n3.isEmpty()) {
                try {
                    Integer.parseInt(n3);
                    n = yVar.n(I10);
                } catch (NumberFormatException unused) {
                    AbstractC0209b.g("SubripParser", "Skipping invalid index: ".concat(n3));
                }
                if (n == null) {
                    AbstractC0209b.g("SubripParser", "Unexpected end");
                    break;
                }
                Matcher matcher = f10140d.matcher(n);
                if (matcher.matches()) {
                    long b7 = b(matcher, 1);
                    long b8 = b(matcher, 6);
                    StringBuilder sb2 = aVar.f10142a;
                    sb2.setLength(0);
                    long j12 = j11;
                    ArrayList arrayList2 = aVar.f10143b;
                    arrayList2.clear();
                    for (String n10 = yVar.n(I10); !TextUtils.isEmpty(n10); n10 = yVar.n(I10)) {
                        if (sb2.length() > 0) {
                            sb2.append("<br>");
                        }
                        String trim = n10.trim();
                        StringBuilder sb3 = new StringBuilder(trim);
                        Matcher matcher2 = f10141e.matcher(trim);
                        int i12 = 0;
                        while (matcher2.find()) {
                            String group = matcher2.group();
                            arrayList2.add(group);
                            int start = matcher2.start() - i12;
                            int length = group.length();
                            sb3.replace(start, start + length, "");
                            i12 += length;
                            j10 = j10;
                        }
                        sb2.append(sb3.toString());
                    }
                    long j13 = j10;
                    Spanned fromHtml = Html.fromHtml(sb2.toString());
                    int i13 = 0;
                    while (true) {
                        if (i13 >= arrayList2.size()) {
                            str = null;
                            break;
                        }
                        str = (String) arrayList2.get(i13);
                        if (str.matches("\\{\\\\an[1-9]\\}")) {
                            break;
                        } else {
                            i13++;
                        }
                    }
                    if (j13 == j12 || b8 >= j13) {
                        interfaceC0214g.accept(new b(J.H(a(fromHtml, str)), b7, b8 - b7));
                    } else if (arrayList != null) {
                        arrayList.add(new b(J.H(a(fromHtml, str)), b7, b8 - b7));
                    }
                    aVar = this;
                    j11 = j12;
                    j10 = j13;
                } else {
                    AbstractC0209b.g("SubripParser", "Skipping invalid timing: ".concat(n));
                    aVar = this;
                }
            }
        }
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                interfaceC0214g.accept((b) it.next());
            }
        }
    }
}
