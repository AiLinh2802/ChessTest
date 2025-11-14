package com.mycompany.chess;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ChessTest {
    private char[][] board;
    private ChessGameEngine engine;
    
    @BeforeEach
    public void setUp() {
        // Initialize empty board
        board = new char[8][8];
        for (int i = 0; i < 8; i++) {
            for (int j = 0; j < 8; j++) {
                board[i][j] = ' ';
            }
        }
    }
    
    // ==================== isPathClear Tests ====================
    
    @Test
    public void testIsPathClear_HorizontalClear() {
        board[0][0] = 'R';
        assertTrue(PieceValidation.isPathClear(board, 0, 0, 0, 5));
    }
    
    @Test
    public void testIsPathClear_HorizontalBlocked() {
        board[0][0] = 'R';
        board[0][3] = 'P';
        assertFalse(PieceValidation.isPathClear(board, 0, 0, 0, 5));
    }
    
    @Test
    public void testIsPathClear_VerticalClear() {
        board[0][0] = 'R';
        assertTrue(PieceValidation.isPathClear(board, 0, 0, 5, 0));
    }
    
    @Test
    public void testIsPathClear_VerticalBlocked() {
        board[0][0] = 'R';
        board[3][0] = 'P';
        assertFalse(PieceValidation.isPathClear(board, 0, 0, 5, 0));
    }
    
    @Test
    public void testIsPathClear_DiagonalClear() {
        board[0][0] = 'B';
        assertTrue(PieceValidation.isPathClear(board, 0, 0, 4, 4));
    }
    
    @Test
    public void testIsPathClear_DiagonalBlocked() {
        board[0][0] = 'B';
        board[2][2] = 'P';
        assertFalse(PieceValidation.isPathClear(board, 0, 0, 4, 4));
    }
    
    @Test
    public void testIsPathClear_OneSquare() {
        board[0][0] = 'R';
        assertTrue(PieceValidation.isPathClear(board, 0, 0, 0, 1));
    }
    
    @Test
    public void testIsPathClear_BackwardHorizontal() {
        board[0][7] = 'R';
        assertTrue(PieceValidation.isPathClear(board, 0, 7, 0, 2));
    }
    
    @Test
    public void testIsPathClear_BackwardVertical() {
        board[7][0] = 'R';
        assertTrue(PieceValidation.isPathClear(board, 7, 0, 2, 0));
    }
    
    @Test
    public void testIsPathClear_BackwardDiagonal() {
        board[7][7] = 'B';
        assertTrue(PieceValidation.isPathClear(board, 7, 7, 3, 3));
    }
    
    @Test
    public void testIsPathClear_NegativeDiagonal() {
        board[0][7] = 'B';
        assertTrue(PieceValidation.isPathClear(board, 0, 7, 4, 3));
    }
    
    @Test
    public void testIsPathClear_NegativeDiagonalBlocked() {
        board[0][7] = 'B';
        board[2][5] = 'P';
        assertFalse(PieceValidation.isPathClear(board, 0, 7, 4, 3));
    }
    
    // ==================== validatePawnMove Tests ====================
    
    @Test
    public void testValidatePawnMove_WhiteOneSquareForward() {
        board[6][4] = 'P';
        assertTrue(PieceValidation.validatePawnMove(board, 'P', 6, 4, 5, 4));
    }
    
    @Test
    public void testValidatePawnMove_BlackOneSquareForward() {
        board[1][4] = 'p';
        assertTrue(PieceValidation.validatePawnMove(board, 'p', 1, 4, 2, 4));
    }
    
    @Test
    public void testValidatePawnMove_WhiteTwoSquaresFromStart() {
        board[6][4] = 'P';
        assertTrue(PieceValidation.validatePawnMove(board, 'P', 6, 4, 4, 4));
    }
    
    @Test
    public void testValidatePawnMove_BlackTwoSquaresFromStart() {
        board[1][4] = 'p';
        assertTrue(PieceValidation.validatePawnMove(board, 'p', 1, 4, 3, 4));
    }
    
    @Test
    public void testValidatePawnMove_WhiteTwoSquaresBlocked() {
        board[6][4] = 'P';
        board[5][4] = 'p';
        assertFalse(PieceValidation.validatePawnMove(board, 'P', 6, 4, 4, 4));
    }
    
    @Test
    public void testValidatePawnMove_WhiteTwoSquaresBlockedAtDestination() {
        board[6][4] = 'P';
        board[4][4] = 'p';
        assertFalse(PieceValidation.validatePawnMove(board, 'P', 6, 4, 4, 4));
    }
    
    @Test
    public void testValidatePawnMove_WhiteCaptureDiagonal() {
        board[5][4] = 'P';
        board[4][5] = 'p';
        assertTrue(PieceValidation.validatePawnMove(board, 'P', 5, 4, 4, 5));
    }
    
    @Test
    public void testValidatePawnMove_BlackCaptureDiagonal() {
        board[2][4] = 'p';
        board[3][3] = 'P';
        assertTrue(PieceValidation.validatePawnMove(board, 'p', 2, 4, 3, 3));
    }
    
    @Test
    public void testValidatePawnMove_WhiteCaptureLeft() {
        board[5][4] = 'P';
        board[4][3] = 'p';
        assertTrue(PieceValidation.validatePawnMove(board, 'P', 5, 4, 4, 3));
    }
    
    @Test
    public void testValidatePawnMove_BlackCaptureRight() {
        board[2][4] = 'p';
        board[3][5] = 'P';
        assertTrue(PieceValidation.validatePawnMove(board, 'p', 2, 4, 3, 5));
    }
    
    @Test
    public void testValidatePawnMove_DiagonalWithoutCapture() {
        board[5][4] = 'P';
        assertFalse(PieceValidation.validatePawnMove(board, 'P', 5, 4, 4, 5));
    }
    
    @Test
    public void testValidatePawnMove_ForwardBlocked() {
        board[5][4] = 'P';
        board[4][4] = 'p';
        assertFalse(PieceValidation.validatePawnMove(board, 'P', 5, 4, 4, 4));
    }
    
    @Test
    public void testValidatePawnMove_WhiteCaptureSameColor() {
        board[5][4] = 'P';
        board[4][5] = 'N';
        assertFalse(PieceValidation.validatePawnMove(board, 'P', 5, 4, 4, 5));
    }
    
    @Test
    public void testValidatePawnMove_BlackCaptureSameColor() {
        board[2][4] = 'p';
        board[3][5] = 'n';
        assertFalse(PieceValidation.validatePawnMove(board, 'p', 2, 4, 3, 5));
    }
    
    @Test
    public void testValidatePawnMove_InvalidMove() {
        board[5][4] = 'P';
        assertFalse(PieceValidation.validatePawnMove(board, 'P', 5, 4, 3, 4));
    }
    
    @Test
    public void testValidatePawnMove_TwoSquaresNotFromStart() {
        board[5][4] = 'P';
        assertFalse(PieceValidation.validatePawnMove(board, 'P', 5, 4, 3, 4));
    }
    
    @Test
    public void testValidatePawnMove_BlackTwoSquaresNotFromStart() {
        board[3][4] = 'p';
        assertFalse(PieceValidation.validatePawnMove(board, 'p', 3, 4, 5, 4));
    }
    
    @Test
    public void testValidatePawnMove_WhiteBackward() {
        board[4][4] = 'P';
        assertFalse(PieceValidation.validatePawnMove(board, 'P', 4, 4, 5, 4));
    }
    
    @Test
    public void testValidatePawnMove_BlackBackward() {
        board[4][4] = 'p';
        assertFalse(PieceValidation.validatePawnMove(board, 'p', 4, 4, 3, 4));
    }
    
    @Test
    public void testValidatePawnMove_WhiteTwoSquaresDiagonal() {
        board[6][4] = 'P';
        assertFalse(PieceValidation.validatePawnMove(board, 'P', 6, 4, 4, 5));
    }
    
    // ==================== validateRookMove Tests ====================
    
    @Test
    public void testValidateRookMove_HorizontalValid() {
        board[0][0] = 'R';
        assertTrue(PieceValidation.validateRookMove(board, 0, 0, 0, 7));
    }
    
    @Test
    public void testValidateRookMove_VerticalValid() {
        board[0][0] = 'R';
        assertTrue(PieceValidation.validateRookMove(board, 0, 0, 7, 0));
    }
    
    @Test
    public void testValidateRookMove_HorizontalBackward() {
        board[0][7] = 'R';
        assertTrue(PieceValidation.validateRookMove(board, 0, 7, 0, 0));
    }
    
    @Test
    public void testValidateRookMove_VerticalBackward() {
        board[7][0] = 'R';
        assertTrue(PieceValidation.validateRookMove(board, 7, 0, 0, 0));
    }
    
    @Test
    public void testValidateRookMove_DiagonalInvalid() {
        board[0][0] = 'R';
        assertFalse(PieceValidation.validateRookMove(board, 0, 0, 4, 4));
    }
    
    @Test
    public void testValidateRookMove_PathBlocked() {
        board[0][0] = 'R';
        board[0][4] = 'P';
        assertFalse(PieceValidation.validateRookMove(board, 0, 0, 0, 7));
    }
    
    @Test
    public void testValidateRookMove_VerticalPathBlocked() {
        board[0][0] = 'R';
        board[4][0] = 'P';
        assertFalse(PieceValidation.validateRookMove(board, 0, 0, 7, 0));
    }
    
    @Test
    public void testValidateRookMove_OneSquare() {
        board[4][4] = 'R';
        assertTrue(PieceValidation.validateRookMove(board, 4, 4, 4, 5));
    }
    
    // ==================== validateKnightMove Tests ====================
    
    @Test
    public void testValidateKnightMove_TwoUpOneRight() {
        board[4][4] = 'N';
        assertTrue(PieceValidation.validateKnightMove(board, 4, 4, 2, 5));
    }
    
    @Test
    public void testValidateKnightMove_TwoUpOneLeft() {
        board[4][4] = 'N';
        assertTrue(PieceValidation.validateKnightMove(board, 4, 4, 2, 3));
    }
    
    @Test
    public void testValidateKnightMove_TwoRightOneUp() {
        board[4][4] = 'N';
        assertTrue(PieceValidation.validateKnightMove(board, 4, 4, 3, 6));
    }
    
    @Test
    public void testValidateKnightMove_TwoRightOneDown() {
        board[4][4] = 'N';
        assertTrue(PieceValidation.validateKnightMove(board, 4, 4, 5, 6));
    }
    
    @Test
    public void testValidateKnightMove_TwoDownOneLeft() {
        board[4][4] = 'N';
        assertTrue(PieceValidation.validateKnightMove(board, 4, 4, 6, 3));
    }
    
    @Test
    public void testValidateKnightMove_TwoDownOneRight() {
        board[4][4] = 'N';
        assertTrue(PieceValidation.validateKnightMove(board, 4, 4, 6, 5));
    }
    
    @Test
    public void testValidateKnightMove_TwoLeftOneUp() {
        board[4][4] = 'N';
        assertTrue(PieceValidation.validateKnightMove(board, 4, 4, 3, 2));
    }
    
    @Test
    public void testValidateKnightMove_TwoLeftOneDown() {
        board[4][4] = 'N';
        assertTrue(PieceValidation.validateKnightMove(board, 4, 4, 5, 2));
    }
    
    @Test
    public void testValidateKnightMove_InvalidStraight() {
        board[4][4] = 'N';
        assertFalse(PieceValidation.validateKnightMove(board, 4, 4, 4, 6));
    }
    
    @Test
    public void testValidateKnightMove_InvalidDiagonal() {
        board[4][4] = 'N';
        assertFalse(PieceValidation.validateKnightMove(board, 4, 4, 6, 6));
    }
    
    @Test
    public void testValidateKnightMove_InvalidOneSquare() {
        board[4][4] = 'N';
        assertFalse(PieceValidation.validateKnightMove(board, 4, 4, 5, 4));
    }
    
    @Test
    public void testValidateKnightMove_InvalidThreeSquares() {
        board[4][4] = 'N';
        assertFalse(PieceValidation.validateKnightMove(board, 4, 4, 1, 4));
    }
    
    // ==================== validateBishopMove Tests ====================
    
    @Test
    public void testValidateBishopMove_DiagonalValid() {
        board[0][0] = 'B';
        assertTrue(PieceValidation.validateBishopMove(board, 0, 0, 7, 7));
    }
    
    @Test
    public void testValidateBishopMove_DiagonalOppositeDirection() {
        board[7][0] = 'B';
        assertTrue(PieceValidation.validateBishopMove(board, 7, 0, 0, 7));
    }
    
    @Test
    public void testValidateBishopMove_DiagonalUpLeft() {
        board[7][7] = 'B';
        assertTrue(PieceValidation.validateBishopMove(board, 7, 7, 0, 0));
    }
    
    @Test
    public void testValidateBishopMove_DiagonalDownRight() {
        board[0][7] = 'B';
        assertTrue(PieceValidation.validateBishopMove(board, 0, 7, 7, 0));
    }
    
    @Test
    public void testValidateBishopMove_HorizontalInvalid() {
        board[0][0] = 'B';
        assertFalse(PieceValidation.validateBishopMove(board, 0, 0, 0, 7));
    }
    
    @Test
    public void testValidateBishopMove_VerticalInvalid() {
        board[0][0] = 'B';
        assertFalse(PieceValidation.validateBishopMove(board, 0, 0, 7, 0));
    }
    
    @Test
    public void testValidateBishopMove_PathBlocked() {
        board[0][0] = 'B';
        board[3][3] = 'P';
        assertFalse(PieceValidation.validateBishopMove(board, 0, 0, 7, 7));
    }
    
    @Test
    public void testValidateBishopMove_OneSquare() {
        board[4][4] = 'B';
        assertTrue(PieceValidation.validateBishopMove(board, 4, 4, 5, 5));
    }
    
    @Test
    public void testValidateBishopMove_InvalidNonDiagonal() {
        board[4][4] = 'B';
        assertFalse(PieceValidation.validateBishopMove(board, 4, 4, 6, 5));
    }
    
    // ==================== validateQueenMove Tests ====================
    
    @Test
    public void testValidateQueenMove_HorizontalValid() {
        board[4][4] = 'Q';
        assertTrue(PieceValidation.validateQueenMove(board, 4, 4, 4, 7));
    }
    
    @Test
    public void testValidateQueenMove_VerticalValid() {
        board[4][4] = 'Q';
        assertTrue(PieceValidation.validateQueenMove(board, 4, 4, 7, 4));
    }
    
    @Test
    public void testValidateQueenMove_DiagonalValid() {
        board[4][4] = 'Q';
        assertTrue(PieceValidation.validateQueenMove(board, 4, 4, 7, 7));
    }
    
    @Test
    public void testValidateQueenMove_HorizontalBackward() {
        board[4][4] = 'Q';
        assertTrue(PieceValidation.validateQueenMove(board, 4, 4, 4, 0));
    }
    
    @Test
    public void testValidateQueenMove_VerticalBackward() {
        board[4][4] = 'Q';
        assertTrue(PieceValidation.validateQueenMove(board, 4, 4, 0, 4));
    }
    
    @Test
    public void testValidateQueenMove_DiagonalUpLeft() {
        board[4][4] = 'Q';
        assertTrue(PieceValidation.validateQueenMove(board, 4, 4, 0, 0));
    }
    
    @Test
    public void testValidateQueenMove_DiagonalDownLeft() {
        board[4][4] = 'Q';
        assertTrue(PieceValidation.validateQueenMove(board, 4, 4, 7, 1));
    }
    
    @Test
    public void testValidateQueenMove_KnightMoveInvalid() {
        board[4][4] = 'Q';
        assertFalse(PieceValidation.validateQueenMove(board, 4, 4, 6, 5));
    }
    
    @Test
    public void testValidateQueenMove_HorizontalBlocked() {
        board[4][4] = 'Q';
        board[4][6] = 'P';
        assertFalse(PieceValidation.validateQueenMove(board, 4, 4, 4, 7));
    }
    
    @Test
    public void testValidateQueenMove_DiagonalBlocked() {
        board[4][4] = 'Q';
        board[6][6] = 'P';
        assertFalse(PieceValidation.validateQueenMove(board, 4, 4, 7, 7));
    }
    
    @Test
    public void testValidateQueenMove_VerticalBlocked() {
        board[4][4] = 'Q';
        board[6][4] = 'P';
        assertFalse(PieceValidation.validateQueenMove(board, 4, 4, 7, 4));
    }
    
    @Test
    public void testValidateQueenMove_InvalidLShape() {
        board[4][4] = 'Q';
        assertFalse(PieceValidation.validateQueenMove(board, 4, 4, 5, 6));
    }
    
    // ==================== validateKingMove Tests ====================
    
    @Test
    public void testValidateKingMove_OneSquareUp() {
        board[4][4] = 'K';
        assertTrue(PieceValidation.validateKingMove(board, 4, 4, 3, 4));
    }
    
    @Test
    public void testValidateKingMove_OneSquareDown() {
        board[4][4] = 'K';
        assertTrue(PieceValidation.validateKingMove(board, 4, 4, 5, 4));
    }
    
    @Test
    public void testValidateKingMove_OneSquareLeft() {
        board[4][4] = 'K';
        assertTrue(PieceValidation.validateKingMove(board, 4, 4, 4, 3));
    }
    
    @Test
    public void testValidateKingMove_OneSquareRight() {
        board[4][4] = 'K';
        assertTrue(PieceValidation.validateKingMove(board, 4, 4, 4, 5));
    }
    
    @Test
    public void testValidateKingMove_OneSquareDiagonalUpLeft() {
        board[4][4] = 'K';
        assertTrue(PieceValidation.validateKingMove(board, 4, 4, 3, 3));
    }
    
    @Test
    public void testValidateKingMove_OneSquareDiagonalUpRight() {
        board[4][4] = 'K';
        assertTrue(PieceValidation.validateKingMove(board, 4, 4, 3, 5));
    }
    
    @Test
    public void testValidateKingMove_OneSquareDiagonalDownLeft() {
        board[4][4] = 'K';
        assertTrue(PieceValidation.validateKingMove(board, 4, 4, 5, 3));
    }
    
    @Test
    public void testValidateKingMove_OneSquareDiagonalDownRight() {
        board[4][4] = 'K';
        assertTrue(PieceValidation.validateKingMove(board, 4, 4, 5, 5));
    }
    
    @Test
    public void testValidateKingMove_TwoSquaresInvalid() {
        board[4][4] = 'K';
        assertFalse(PieceValidation.validateKingMove(board, 4, 4, 6, 4));
    }
    
    @Test
    public void testValidateKingMove_TwoSquaresDiagonalInvalid() {
        board[4][4] = 'K';
        assertFalse(PieceValidation.validateKingMove(board, 4, 4, 6, 6));
    }
    
    @Test
    public void testValidateKingMove_KnightMoveInvalid() {
        board[4][4] = 'K';
        assertFalse(PieceValidation.validateKingMove(board, 4, 4, 6, 5));
    }
    
    @Test
    public void testValidateKingMove_ThreeSquaresInvalid() {
        board[4][4] = 'K';
        assertFalse(PieceValidation.validateKingMove(board, 4, 4, 7, 4));
    }
    
    @Test
    public void testValidateKingMove_StayInPlace() {
        board[4][4] = 'K';
        assertTrue(PieceValidation.validateKingMove(board, 4, 4, 4, 4));
    }
}