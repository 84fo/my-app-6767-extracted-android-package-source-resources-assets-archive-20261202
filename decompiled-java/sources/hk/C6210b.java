package hk;

import android.content.Context;
import java.util.regex.Pattern;
import p598ym.C13292a;

/* JADX INFO: renamed from: hk.b */
/* JADX INFO: loaded from: classes2.dex */
public class C6210b {

    /* JADX INFO: renamed from: a */
    public Pattern f23675a;

    /* JADX INFO: renamed from: b */
    public final C13292a f23676b;

    public C6210b(String str) {
        this.f23676b = new C13292a(str);
    }

    /* JADX INFO: renamed from: a */
    public void m26897a(Context context, String str, String str2) {
        this.f23676b.m50770e(context, str, str2);
    }

    /* JADX INFO: renamed from: b */
    public boolean m26898b(String str) {
        if (this.f23675a == null) {
            this.f23675a = Pattern.compile("(?:(?:http|https):\\/\\/)?(?:[^.]+\\.)?(?:facebook\\.com|twitter\\.com|twitch\\.tv|youtube\\.com|discord\\.gg)(?:\\/.*)?");
        }
        return this.f23675a.matcher(str).matches();
    }
}
