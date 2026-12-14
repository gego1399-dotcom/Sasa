package androidx.room;

import q4.InterfaceC4643a;

/* loaded from: classes.dex */
public abstract class L implements M {
    private final String identityHash;
    private final String legacyIdentityHash;
    private final int version;

    public L(int i10, String str, String str2) {
        this.version = i10;
        this.identityHash = str;
        this.legacyIdentityHash = str2;
    }

    public abstract void createAllTables(InterfaceC4643a interfaceC4643a);

    public abstract void dropAllTables(InterfaceC4643a interfaceC4643a);

    public final String getIdentityHash() {
        return this.identityHash;
    }

    public final String getLegacyIdentityHash() {
        return this.legacyIdentityHash;
    }

    public final int getVersion() {
        return this.version;
    }

    public abstract void onCreate(InterfaceC4643a interfaceC4643a);

    public abstract void onOpen(InterfaceC4643a interfaceC4643a);

    public abstract void onPostMigrate(InterfaceC4643a interfaceC4643a);

    public abstract void onPreMigrate(InterfaceC4643a interfaceC4643a);

    public abstract K onValidateSchema(InterfaceC4643a interfaceC4643a);
}
