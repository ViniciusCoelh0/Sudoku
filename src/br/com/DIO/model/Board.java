package br.com.DIO.model;

import java.util.Collection;
import java.util.List;

import static java.util.Objects.isNull;
import static java.util.Objects.nonNull;

public class Board {

    private final List<List<Space>> spaces;

    public Board(List<List<Space>> space) {
        this.spaces = space;
    }

    public List<List<Space>> getSpace() {
        return spaces;
    }

    public GameStatusEnum getStatus(){
        if(spaces.stream().flatMap(Collection::stream).noneMatch(s -> s.isFixo() && nonNull(s.getAtual()))){
            return GameStatusEnum.NON_STARTED;
        }
        return spaces.stream().flatMap(Collection::stream).anyMatch(s -> isNull(s.getAtual())) ? GameStatusEnum.INCOMPLET : GameStatusEnum.COMPLETE;
    }

    public boolean hasErrors(){
        if(getStatus() == GameStatusEnum.NON_STARTED){
            return false;
        }
        return spaces.stream().flatMap(Collection::stream).anyMatch(s -> nonNull(s.getAtual()) && !s.getAtual().equals(s.getEsperado()));
    }

    public boolean changeValue(final int col, final int row, final int value){
        var space = spaces.get(col).get(row);
        if(space.isFixo()){
            return false;
        }

        space.setAtual(value);
        return true;
    }

    public boolean clearValue(final int col, final int row){
        var space = spaces.get(col).get(row);
        if(space.isFixo()){
            return false;
        }
        space.clearSpace();
        return true;
    }

    public void reset(){
        spaces.forEach(c -> c.forEach(Space::clearSpace));
    }

    public boolean gameIsFinish(){
        return hasErrors() && getStatus() == GameStatusEnum.COMPLETE;
    }

}
