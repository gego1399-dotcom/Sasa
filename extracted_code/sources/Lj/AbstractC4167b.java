package lj;

import com.adjust.sdk.Constants;
import java.net.URI;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Level;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* renamed from: lj.b, reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC4167b {

    /* renamed from: a, reason: collision with root package name */
    public static final Logger f51481a = Logger.getLogger(AbstractC4167b.class.getName());

    /* renamed from: b, reason: collision with root package name */
    public static final ConcurrentHashMap f51482b = new ConcurrentHashMap();

    public static o a(String str, C4166a c4166a) {
        h hVar;
        o oVar;
        String str2;
        URI uri = new URI(str);
        Pattern pattern = q.f51525a;
        String scheme = uri.getScheme();
        if (scheme == null || !scheme.matches("^https?|wss?$")) {
            scheme = Constants.SCHEME;
        }
        int port = uri.getPort();
        if (port == -1) {
            if ("http".equals(scheme) || "ws".equals(scheme)) {
                port = 80;
            } else if (Constants.SCHEME.equals(scheme) || "wss".equals(scheme)) {
                port = 443;
            }
        }
        String rawPath = uri.getRawPath();
        if (rawPath == null || rawPath.length() == 0) {
            rawPath = "/";
        }
        String rawUserInfo = uri.getRawUserInfo();
        String rawQuery = uri.getRawQuery();
        String rawFragment = uri.getRawFragment();
        String host = uri.getHost();
        if (host == null) {
            String rawAuthority = uri.getRawAuthority();
            if (rawAuthority == null) {
                throw new RuntimeException("unable to parse the host from the authority");
            }
            Matcher matcher = q.f51525a.matcher(rawAuthority);
            if (!matcher.matches()) {
                throw new RuntimeException("unable to parse the host from the authority");
            }
            host = matcher.group(2);
        }
        StringBuilder o3 = j0.f.o(scheme, "://");
        o3.append(rawUserInfo != null ? rawUserInfo.concat("@") : "");
        o3.append(host);
        o3.append(port != -1 ? j0.f.f(port, ":") : "");
        o3.append(rawPath);
        o3.append(rawQuery != null ? "?".concat(rawQuery) : "");
        o3.append(rawFragment != null ? "#".concat(rawFragment) : "");
        URI create = URI.create(o3.toString());
        String str3 = scheme + "://" + host + ":" + port;
        ConcurrentHashMap concurrentHashMap = f51482b;
        boolean z5 = concurrentHashMap.containsKey(str3) && ((h) concurrentHashMap.get(str3)).f51504p.containsKey(create.getPath());
        String query = create.getQuery();
        if (query != null && ((str2 = c4166a.n) == null || str2.isEmpty())) {
            c4166a.n = query;
        }
        if (z5) {
            Logger logger = f51481a;
            if (logger.isLoggable(Level.FINE)) {
                logger.fine("ignoring socket cache for " + create);
            }
            hVar = new h(create, c4166a);
        } else {
            if (!concurrentHashMap.containsKey(str3)) {
                Logger logger2 = f51481a;
                if (logger2.isLoggable(Level.FINE)) {
                    logger2.fine("new io instance for " + create);
                }
                concurrentHashMap.putIfAbsent(str3, new h(create, c4166a));
            }
            hVar = (h) concurrentHashMap.get(str3);
        }
        String path = create.getPath();
        synchronized (hVar.f51504p) {
            try {
                oVar = (o) hVar.f51504p.get(path);
                if (oVar == null) {
                    oVar = new o(hVar, path, c4166a);
                    hVar.f51504p.put(path, oVar);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return oVar;
    }
}
