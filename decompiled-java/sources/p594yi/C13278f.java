package p594yi;

import java.util.ArrayList;
import p340ok.C9724t;

/* JADX INFO: renamed from: yi.f */
/* JADX INFO: loaded from: classes2.dex */
public class C13278f {

    /* JADX INFO: renamed from: c */
    public static ArrayList<C13278f> f48580c;

    /* JADX INFO: renamed from: d */
    public static C13278f f48581d = new C13278f("en_us", "en");

    /* JADX INFO: renamed from: e */
    public static C13278f f48582e = new C13278f("es_es", "es");

    /* JADX INFO: renamed from: f */
    public static C13278f f48583f = new C13278f("fr_fr", "fr");

    /* JADX INFO: renamed from: g */
    public static C13278f f48584g = new C13278f("it_it", "it");

    /* JADX INFO: renamed from: a */
    public String f48585a;

    /* JADX INFO: renamed from: b */
    public String f48586b;

    static {
        ArrayList<C13278f> arrayList = new ArrayList<>();
        f48580c = arrayList;
        arrayList.add(f48581d);
        f48580c.add(f48582e);
        f48580c.add(f48583f);
        f48580c.add(f48584g);
        f48580c.add(new C13278f("de_de", "de"));
        f48580c.add(new C13278f("id_id", "id"));
        f48580c.add(new C13278f("ja_jp", "ja"));
        f48580c.add(new C13278f("ko_kr", "ko"));
        f48580c.add(new C13278f("pt_br", "pt"));
        f48580c.add(new C13278f("ru_ru", "ru"));
        f48580c.add(new C13278f("th_th", "th"));
        f48580c.add(new C13278f("tr_tr", "tr"));
        f48580c.add(new C13278f("vi_vn", "vi"));
        f48580c.add(new C13278f("zh_tw", "zh_TW"));
        if (C9724t.m38980k()) {
            f48580c.add(new C13278f("zh_cjv", "zh_CN"));
        } else {
            f48580c.add(new C13278f("zh_cn", "zh_CN"));
        }
    }

    public C13278f(String str, String str2) {
        this.f48585a = str;
        this.f48586b = str2;
    }

    /* JADX INFO: renamed from: a */
    public static C13278f m50742a(String str) {
        ArrayList<C13278f> arrayList = f48580c;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            C13278f c13278f = arrayList.get(i10);
            i10++;
            C13278f c13278f2 = c13278f;
            if (c13278f2.m50744c().equals(str) || c13278f2.m50744c().equals(str.split("_")[0])) {
                return c13278f2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    public static C13278f m50743b(String str) {
        ArrayList<C13278f> arrayList = f48580c;
        int size = arrayList.size();
        int i10 = 0;
        while (i10 < size) {
            C13278f c13278f = arrayList.get(i10);
            i10++;
            C13278f c13278f2 = c13278f;
            if (c13278f2.m50745d().equals(str)) {
                return c13278f2;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public String m50744c() {
        return this.f48586b;
    }

    /* JADX INFO: renamed from: d */
    public String m50745d() {
        return this.f48585a;
    }

    public String toString() {
        return "LocaleValue{'" + this.f48585a + "','" + this.f48586b + "'}";
    }
}
