package com.shakebugs.shake.internal;

import com.shakebugs.shake.internal.data.db.models.DbUser;
import com.shakebugs.shake.internal.domain.models.User;
import java.util.Map;

/* loaded from: classes4.dex */
public final class ha {
    public final User a(DbUser dbUser) {
        String str;
        Map<String, String> map;
        String endUserId;
        User user = new User(0, null, null, null, false, 31, null);
        user.setId(dbUser != null ? dbUser.getId() : 0);
        String str2 = "";
        if (dbUser == null || (str = dbUser.getUserId()) == null) {
            str = "";
        }
        user.setUserId(str);
        if (dbUser != null && (endUserId = dbUser.getEndUserId()) != null) {
            str2 = endUserId;
        }
        user.setEndUserId(str2);
        if (dbUser == null || (map = dbUser.getMetadata()) == null) {
            map = kotlin.collections.t.f50853a;
        }
        user.setMetadata(map);
        user.setSynced(dbUser != null ? dbUser.isSynced() : false);
        return user;
    }
}
