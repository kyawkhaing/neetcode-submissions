class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<String,Set<Character>> map = new HashMap<>();

        for(int i=0;i<9;i++){
            map.putIfAbsent("_x"+i, new HashSet<Character>());
            int x_3 = i / 3;
            for(int y=0;y<9;y++){
           
                if(board[i][y] == '.') continue;

                map.putIfAbsent("_y"+y, new HashSet<Character>());
                int y_3= y / 3;
                map.putIfAbsent("_3"+x_3+""+y_3, new HashSet<Character>());

               if (map.get("_x"+i).contains(board[i][y])) return false;
               if (map.get("_y"+y).contains(board[i][y])) return false;
               if (map.get("_3"+x_3+""+y_3).contains(board[i][y])) return false;
            
               map.get("_x"+i).add(board[i][y]);
               map.get("_y"+y).add(board[i][y]);
               map.get("_3"+x_3+""+y_3).add(board[i][y]);
            }
        }

        return true;   
    }
}
