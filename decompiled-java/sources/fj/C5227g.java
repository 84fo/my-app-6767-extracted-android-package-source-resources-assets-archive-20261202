package fj;

import com.roblox.client.C2943c;

/* JADX INFO: renamed from: fj.g */
/* JADX INFO: loaded from: classes2.dex */
public class C5227g extends C5229i {

    /* JADX INFO: renamed from: h */
    public int f20751h;

    public C5227g(C2943c c2943c, String str) {
        super(c2943c);
        this.f20751h = m24283g(str);
    }

    @Override // fj.C5229i, fj.C5226f.e
    /* JADX INFO: renamed from: d */
    public int mo24282d() {
        return this.f20751h;
    }

    /* JADX INFO: renamed from: g */
    public final int m24283g(String str) {
        String lowerCase = str.toLowerCase();
        lowerCase.getClass();
        switch (lowerCase) {
            case "groups":
            case "group":
                return 5;
            case "player":
            case "players":
                return 1;
            default:
                return super.mo24282d();
        }
    }
}
