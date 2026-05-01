package com.xz.bt.mcu.android.ControlViews;

import java.io.Serializable;

public class Link implements Serializable {

    public int dir;
    public int type;
    public int index;

    public Link(int d,int t,int i)
    {
        dir = d;
        type = t;
        index = i;
    }
}
