package p356p3;

import android.content.Context;
import android.database.Cursor;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: p3.c */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9890c extends AbstractC9888a {

    /* JADX INFO: renamed from: i */
    public int f37175i;

    /* JADX INFO: renamed from: j */
    public int f37176j;

    /* JADX INFO: renamed from: k */
    public LayoutInflater f37177k;

    @Deprecated
    public AbstractC9890c(Context context, int i10, Cursor cursor, boolean z10) {
        super(context, cursor, z10);
        this.f37176j = i10;
        this.f37175i = i10;
        this.f37177k = (LayoutInflater) context.getSystemService("layout_inflater");
    }

    @Override // p356p3.AbstractC9888a
    /* JADX INFO: renamed from: f */
    public View mo39464f(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f37177k.inflate(this.f37176j, viewGroup, false);
    }

    @Override // p356p3.AbstractC9888a
    /* JADX INFO: renamed from: g */
    public View mo39465g(Context context, Cursor cursor, ViewGroup viewGroup) {
        return this.f37177k.inflate(this.f37175i, viewGroup, false);
    }
}
