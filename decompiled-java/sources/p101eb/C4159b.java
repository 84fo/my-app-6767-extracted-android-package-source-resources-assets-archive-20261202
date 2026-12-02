package p101eb;

import java.util.Arrays;

/* JADX INFO: renamed from: eb.b */
/* JADX INFO: loaded from: classes.dex */
public class C4159b extends C4160c {

    /* JADX INFO: renamed from: a */
    public Object[] f17183a = new Object[4];

    /* JADX INFO: renamed from: b */
    public int f17184b = 0;

    /* JADX INFO: renamed from: c */
    public boolean f17185c;

    public C4159b(int i10) {
    }

    /* JADX INFO: renamed from: a */
    public final C4159b m20544a(Object obj) {
        int i10;
        obj.getClass();
        int length = this.f17183a.length;
        int i11 = this.f17184b;
        int i12 = i11 + 1;
        if (i12 < 0) {
            throw new IllegalArgumentException("cannot store more than Integer.MAX_VALUE elements");
        }
        if (i12 <= length) {
            i10 = length;
        } else {
            i10 = (length >> 1) + length + 1;
            if (i10 < i12) {
                int iHighestOneBit = Integer.highestOneBit(i11);
                i10 = iHighestOneBit + iHighestOneBit;
            }
            if (i10 < 0) {
                i10 = Integer.MAX_VALUE;
            }
        }
        if (i10 > length || this.f17185c) {
            this.f17183a = Arrays.copyOf(this.f17183a, i10);
            this.f17185c = false;
        }
        Object[] objArr = this.f17183a;
        int i13 = this.f17184b;
        this.f17184b = i13 + 1;
        objArr[i13] = obj;
        return this;
    }
}
