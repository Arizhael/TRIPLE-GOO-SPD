/*
 * Pixel Dungeon
 * Copyright (C) 2012-2015 Oleg Dolya
 *
 * Shattered Pixel Dungeon
 * Copyright (C) 2014-2026 Evan Debenham
 *
 * This program is free software: you can redistribute it and/or modify
 * it under the terms of the GNU General Public License as published by
 * the Free Software Foundation, either version 3 of the License, or
 * (at your option) any later version.
 *
 * This program is distributed in the hope that it will be useful,
 * but WITHOUT ANY WARRANTY; without even the implied warranty of
 * MERCHANTABILITY or FITNESS FOR A PARTICULAR PURPOSE.  See the
 * GNU General Public License for more details.
 *
 * You should have received a copy of the GNU General Public License
 * along with this program.  If not, see <http://www.gnu.org/licenses/>
 */

package com.shatteredpixel.shatteredpixeldungeon.levels.rooms.sewerboss;

import com.shatteredpixel.shatteredpixeldungeon.actors.mobs.Goo;
import com.shatteredpixel.shatteredpixeldungeon.levels.Level;
import com.shatteredpixel.shatteredpixeldungeon.levels.Terrain;
import com.shatteredpixel.shatteredpixeldungeon.levels.painters.Painter;
import com.shatteredpixel.shatteredpixeldungeon.levels.rooms.connection.PerimeterRoom;
import com.shatteredpixel.shatteredpixeldungeon.levels.SewerBossLevel;
import com.watabou.utils.Point;
import com.watabou.utils.Random;

import java.util.ArrayList;

public class ThinPillarsGooRoom extends GooBossRoom {
	
	@Override
	public void paint(Level level) {

		System.out.println("ENTRO A THIN PILLARS");
		
		Painter.fill( level, this, Terrain.WALL );
		Painter.fill( level, this, 1 , Terrain.WATER );
		
		int pillarW = (width() == 14 ? 4: 2) + width()%2;
		int pillarH = (height() == 14 ? 4: 2) + height()%2;
		
		if (height() < 12){
			Painter.fill(level, left + (width()-pillarW)/2, top+2, pillarW, 1, Terrain.WALL);
			Painter.fill(level, left + (width()-pillarW)/2, bottom-2, pillarW, 1, Terrain.WALL);
		} else {
			Painter.fill(level, left + (width()-pillarW)/2, top+3, pillarW, 1, Terrain.WALL);
			Painter.fill(level, left + (width()-pillarW)/2, bottom-3, pillarW, 1, Terrain.WALL);
		}
		
		if (width() < 12){
			Painter.fill(level, left + 2, top + (height() - pillarH)/2, 1, pillarH, Terrain.WALL);
			Painter.fill(level, right - 2, top + (height() - pillarH)/2, 1, pillarH, Terrain.WALL);
		} else {
			Painter.fill(level, left + 3, top + (height() - pillarH)/2, 1, pillarH, Terrain.WALL);
			Painter.fill(level, right - 3, top + (height() - pillarH)/2, 1, pillarH, Terrain.WALL);
		}
		
		PerimeterRoom.fillPerimiterPaths(level, this, Terrain.EMPTY_SP);
		
		for (Door door : connected.values()) {
			door.set(Door.Type.REGULAR);
		}

		setupGooNest(level);

// Obtener la referencia al nivel del jefe
		SewerBossLevel bossLevel = (SewerBossLevel) level;

// Solo si esta sala es ThinPillars se decide el evento del 100%
		bossLevel.tripleGooMode = Random.Int(100) < 100;

		if (bossLevel.tripleGooMode) {

			bossLevel.tripleGooRemaining = 3;

			ArrayList<Integer> cells = randomSpawnCells(level);

			for (int i = 0; i < 3; i++) {

				int cell = Random.element(cells);
				cells.remove((Integer) cell);

				Goo boss = new Goo();

				boss.tripleEventGoo = true;

				boss.pos = cell;

				level.mobs.add(boss);

			}

		} else {

			Goo boss = new Goo();

			boss.pos = level.pointToCell(center());

			level.mobs.add(boss);

		}
		
	}

	private ArrayList<Integer> randomSpawnCells(Level level){

		ArrayList<Integer> cells = new ArrayList<>();

		System.out.println("Celdas disponibles: " + cells.size());

		for (int x = left + 1; x < right; x++){
			for (int y = top + 1; y < bottom; y++){

				int cell = level.pointToCell(new Point(x, y));

				if (level.map[cell] != Terrain.WALL){
					cells.add(cell);
				}

			}
		}

		return cells;
	}
	
}
