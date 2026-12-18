package com.dao.impl;

import com.dao.MySampleDao;

public class MySampleDaoImpl  implements MySampleDao
{
    @Override
    public int sum(int x, int y) {
        return x+y;
    }
}
