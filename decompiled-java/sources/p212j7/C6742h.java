package p212j7;

import android.graphics.Path;
import java.util.ArrayList;
import java.util.List;
import p327o7.C9109i;
import p327o7.C9115o;

/* JADX INFO: renamed from: j7.h */
/* JADX INFO: loaded from: classes3.dex */
public class C6742h {

    /* JADX INFO: renamed from: a */
    public final List<AbstractC6735a<C9115o, Path>> f26062a;

    /* JADX INFO: renamed from: b */
    public final List<AbstractC6735a<Integer, Integer>> f26063b;

    /* JADX INFO: renamed from: c */
    public final List<C9109i> f26064c;

    public C6742h(List<C9109i> list) {
        this.f26064c = list;
        this.f26062a = new ArrayList(list.size());
        this.f26063b = new ArrayList(list.size());
        for (int i10 = 0; i10 < list.size(); i10++) {
            this.f26062a.add(list.get(i10).m37319b().mo35562a());
            this.f26063b.add(list.get(i10).m37320c().mo35562a());
        }
    }

    /* JADX INFO: renamed from: a */
    public List<AbstractC6735a<C9115o, Path>> m28641a() {
        return this.f26062a;
    }

    /* JADX INFO: renamed from: b */
    public List<C9109i> m28642b() {
        return this.f26064c;
    }

    /* JADX INFO: renamed from: c */
    public List<AbstractC6735a<Integer, Integer>> m28643c() {
        return this.f26063b;
    }
}
