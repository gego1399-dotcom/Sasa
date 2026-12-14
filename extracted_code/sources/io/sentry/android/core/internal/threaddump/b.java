package io.sentry.android.core.internal.threaddump;

import io.flutter.plugin.platform.y;
import io.sentry.C3856f1;
import io.sentry.SentryOptions;
import io.sentry.protocol.u;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: h, reason: collision with root package name */
    public static final Pattern f48454h = Pattern.compile("\"(.*)\" (.*) ?prio=(\\d+)\\s+tid=(\\d+)\\s*(.*)");

    /* renamed from: i, reason: collision with root package name */
    public static final Pattern f48455i = Pattern.compile("\"(.*)\" (.*) ?sysTid=(\\d+)");

    /* renamed from: j, reason: collision with root package name */
    public static final Pattern f48456j = Pattern.compile("----- pid (\\d+) at .*");

    /* renamed from: k, reason: collision with root package name */
    public static final Pattern f48457k = Pattern.compile("\\s*\\|\\s*sysTid=(\\d+).*");

    /* renamed from: l, reason: collision with root package name */
    public static final Pattern f48458l = Pattern.compile(" *(?:native: )?#(\\d+) \\S+ ([0-9a-fA-F]+)\\s+((.*?)(?:\\s+\\(deleted\\))?(?:\\s+\\(offset (.*?)\\))?)(?:\\s+\\((?:\\?\\?\\?|(.*?)(?:\\+(\\d+))?)\\))?(?:\\s+\\(BuildId: (.*?)\\))?");
    public static final Pattern m = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\((.*):([\\d-]+)\\)");
    public static final Pattern n = Pattern.compile(" *at (?:(.+)\\.)?([^.]+)\\.([^.]+)\\(Native method\\)");

    /* renamed from: o, reason: collision with root package name */
    public static final Pattern f48459o = Pattern.compile(" *- locked \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: p, reason: collision with root package name */
    public static final Pattern f48460p = Pattern.compile(" *- sleeping on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: q, reason: collision with root package name */
    public static final Pattern f48461q = Pattern.compile(" *- waiting on \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: r, reason: collision with root package name */
    public static final Pattern f48462r = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)");

    /* renamed from: s, reason: collision with root package name */
    public static final Pattern f48463s = Pattern.compile(" *- waiting to lock \\<([0x0-9a-fA-F]{1,16})\\> \\(a (?:(.+)\\.)?([^.]+)\\)(?: held by thread (\\d+))");

    /* renamed from: t, reason: collision with root package name */
    public static final Pattern f48464t = Pattern.compile(" *- waiting to lock an unknown object");
    public static final Pattern u = Pattern.compile("\\s+");

    /* renamed from: a, reason: collision with root package name */
    public final SentryOptions f48465a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f48466b;

    /* renamed from: c, reason: collision with root package name */
    public Long f48467c;

    /* renamed from: d, reason: collision with root package name */
    public final Zg.a f48468d;

    /* renamed from: g, reason: collision with root package name */
    public final y f48471g = new y(3, false);

    /* renamed from: e, reason: collision with root package name */
    public final HashMap f48469e = new HashMap();

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f48470f = new ArrayList();

    public b(SentryOptions sentryOptions, boolean z5) {
        this.f48465a = sentryOptions;
        this.f48466b = z5;
        this.f48468d = new Zg.a(20, sentryOptions);
    }

    public static void a(u uVar, C3856f1 c3856f1) {
        Map map = uVar.f49451j;
        if (map == null) {
            map = new HashMap();
        }
        C3856f1 c3856f12 = (C3856f1) map.get(c3856f1.f49092b);
        if (c3856f12 != null) {
            c3856f12.f49091a = Math.max(c3856f12.f49091a, c3856f1.f49091a);
        } else {
            String str = c3856f1.f49092b;
            C3856f1 c3856f13 = new C3856f1();
            c3856f13.f49091a = c3856f1.f49091a;
            c3856f13.f49092b = str;
            c3856f13.f49093c = c3856f1.f49093c;
            c3856f13.f49094d = c3856f1.f49094d;
            c3856f13.f49095e = c3856f1.f49095e;
            c3856f13.f49096f = io.sentry.util.a.m(c3856f1.f49096f);
            map.put(str, c3856f13);
        }
        uVar.f49451j = map;
    }

    public static Long b(Matcher matcher, int i10) {
        String group = matcher.group(i10);
        if (group == null || group.length() == 0) {
            return null;
        }
        return Long.valueOf(Long.parseLong(group));
    }

    public static boolean c(Matcher matcher, String str) {
        matcher.reset(str);
        return matcher.matches();
    }

    /* JADX WARN: Code restructure failed: missing block: B:119:0x0351, code lost:
    
        if (r1 >= 0) goto L120;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02db, code lost:
    
        r34 = r2;
     */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0593  */
    /* JADX WARN: Removed duplicated region for block: B:194:0x02db A[EDGE_INSN: B:194:0x02db->B:193:0x02db BREAK  A[LOOP:1: B:91:0x02c5->B:106:0x056d], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0597  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x059c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02c9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void d(A1.f r37) {
        /*
            Method dump skipped, instructions count: 1510
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: io.sentry.android.core.internal.threaddump.b.d(A1.f):void");
    }
}
